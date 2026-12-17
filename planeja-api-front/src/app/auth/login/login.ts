import { CommonModule } from '@angular/common';
import { Component, inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../auth-service';
import { ToastrService } from 'ngx-toastr';
import { Router, RouterModule } from '@angular/router';
import { CadastroUsuarioForm, LoginForm } from '../dados-auth';

interface AuthForm {
  nome: FormControl<string>;
  login: FormControl<string>;
  senha: FormControl<string>;
}

@Component({
  selector: 'app-login',
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './login.html',
  styleUrl: './login.scss',
})
export class Login implements OnInit {

  form!: FormGroup<AuthForm>;
  modo: 'login' | 'cadastro' = 'login';

  authService = inject(AuthService);
  router = inject(Router);
  toast = inject(ToastrService);

  ngOnInit(): void {
    this.form = new FormGroup<AuthForm>({
      nome: new FormControl<string>('', { nonNullable: true}),
      login: new FormControl<string>('', { nonNullable: true, validators: Validators.required}),
      senha: new FormControl<string>('', { nonNullable: true, validators: [Validators.required, Validators.minLength(6)]})
    });

    if(this.authService.isAutenticado()) {
      this.router.navigate(['paginas/dashboard']);
    }
  }

  alterarModo(modo: 'login' | 'cadastro'): void {
    this.modo = modo;

    if(modo === 'cadastro') {
      this.form.controls.nome.setValidators(Validators.required);
    } else {
      this.form.controls.nome.clearValidators();
    }

    this.form.controls.nome.updateValueAndValidity();
  }

  handleSubmit() : void {
    console.log('Submit executado');
  console.log('Formulário válido:', this.form.valid);
  console.log('Valores:', this.form.value);
  console.log('Erros:', { nome: this.form.controls.nome.errors,
    login: this.form.controls.login.errors,
    senha: this.form.controls.senha.errors
  });
    if(this.form.invalid) {
      this.form.markAllAsTouched();
      this.toast.error('Verifique os dados informados');
      return ;
    }

    if(this.modo === 'cadastro') {
      const dadosCadastro = this.form.value as CadastroUsuarioForm
      this.authService.cadastrar(dadosCadastro).subscribe({
        next: () => this.onAuthSuccess(),
        error: response => this.onAuthError(response)
      });
      return ;
    }

    const dadosLogin = this.form.value as LoginForm
    this.authService.login(dadosLogin).subscribe({
      next: () => this.onAuthSuccess(),
      error: response => this.onAuthError(response)
    });
  }

  onAuthSuccess(): void {
    this.router.navigate(['paginas/dashboard']);
  }

  onAuthError(response: any): void {
    if(response.status === 401) {
      this.toast.error('Login ou senha invalidos');
      return;
    }

    if(response.status === 422) {
      this.toast.error('Verifique os dados informados');
      return;
    }

    this.toast.error('Ocorreu um erro ao autenticar');
  }

}
