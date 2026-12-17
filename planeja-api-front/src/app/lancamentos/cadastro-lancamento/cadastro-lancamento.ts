import { Component, inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { DadosLancamentoForm, TipoLancamento } from '../dados-lancamentos';
import { ToastrService } from 'ngx-toastr';
import { LancamentoService } from '../lancamento-service';
import { DetalhesCategoria } from '../../categorias/dados-categoria';
import { DetalhesCartao } from '../../cartoes/dados-cartao';
import { Header } from '../../common/components/header/header';
import { CommonModule } from '@angular/common';
import { forkJoin } from 'rxjs';
import { NgxMaskDirective } from 'ngx-mask';
import { ValidationErrorResponse } from '../../common/validation/validation-error-model';
import { RouterLink } from '@angular/router';

interface CadastroLancamentoForm {
  categoriaId: FormControl<string>
  descricao: FormControl<string>
  data: FormControl<string>
  valor: FormControl<string>
  tipo:FormControl<TipoLancamento | ''>
  cartaoId: FormControl<string>
}

@Component({
  selector: 'app-cadastro-lancamento',
  imports: [Header, ReactiveFormsModule, CommonModule, NgxMaskDirective, RouterLink],
  templateUrl: './cadastro-lancamento.html',
  styleUrl: './cadastro-lancamento.scss',
})

export class CadastroLancamento implements OnInit {
  form!: FormGroup<CadastroLancamentoForm>;
  toast = inject(ToastrService);
  service = inject(LancamentoService);

  categoriasAtivas: DetalhesCategoria[] = [];
  cartoesAtivos: DetalhesCartao[] = [];

  ngOnInit(): void {
    this.form = new FormGroup<CadastroLancamentoForm>( {
      categoriaId: new FormControl<string>('', {nonNullable: true, validators: Validators.required}),
      descricao: new FormControl<string>('', {nonNullable: true, validators: Validators.required}),
      data: new FormControl<string>('', {nonNullable: true, validators: Validators.required}),
      valor: new FormControl<string>('', {nonNullable: true, validators: [Validators.required, Validators.min(1)]}),
      tipo: new FormControl<TipoLancamento | ''>('', {nonNullable: true, validators: Validators.required}),
      cartaoId: new FormControl<string>('', {nonNullable: true}),
  })

  this.inicializarDropdowns();
  }

  inicializarDropdowns() {
    forkJoin({
      categorias: this.service.listarCategoriasDisponíveis(),
      cartoes: this.service.listarCartoesDisponíveis()
    }).subscribe({
      next: (resultado) => {
        this.categoriasAtivas = resultado.categorias;
        this.cartoesAtivos = resultado.cartoes;
      },
      error: () => this.toast.error("Erro ao carregar categorias e cartoes"),
    })
  }

  handleSubmit() {
    if(this.isFormInvalid()) {
      return;
    }

    const dados = this.form.value as DadosLancamentoForm;
    dados.valor = this.parseValor(dados.valor);
    this.service.criar(dados).subscribe({
      next: () => {
        this.toast.success('Lancamento cadastrado com sucesso!');
        this.form.reset();
      },
      error: (error) => this.onApiError(error)
    })
  }

  isDespesa() {
    return this.form.controls.tipo.value === 'DESPESA';
  }

  handleTypeChange() {
    if(!this.isDespesa()) {
      this.form.controls.cartaoId.setValue('');
      this.form.controls.cartaoId.setErrors(null);
    }
  }

  
  isFormInvalid() : boolean {
    if(this.form.invalid) {
      this.form.markAllAsTouched();
      this.toast.error("Erro de validação. verifique os valores informados");
      return true;
    }
      return false;
  }

   private aplicarErrosValidacao(error: ValidationErrorResponse) {
      error.camposInvalidos.forEach(ci => {
        const control = this.form.get(ci.campo);
        if(control) {
          control.setErrors({ apiError: ci.erro})
          control.markAsTouched();
        }
      })
    }
  
    private onApiError(response:any) : void {
      if(response.status === 422) {
        this.aplicarErrosValidacao(response.error)
        this.toast.error("Erro de validação. verifique os valores informados")
      }
        this.toast.error('Ocorreu um erro ao processar a requisição');
        console.log(response.error);
  
    }

    private parseValor(valorMascarado: string) : string {
      
      if(!valorMascarado) {
        return '';
      }

      const valorNormalizado = valorMascarado.replace(/\./g,'').replace(',','.')

      return valorNormalizado;
    }
}
