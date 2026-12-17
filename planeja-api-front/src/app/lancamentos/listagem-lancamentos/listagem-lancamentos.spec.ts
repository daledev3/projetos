import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ListagemLancamentos } from './listagem-lancamentos';

describe('ListagemLancamentos', () => {
  let component: ListagemLancamentos;
  let fixture: ComponentFixture<ListagemLancamentos>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ListagemLancamentos],
    }).compileComponents();

    fixture = TestBed.createComponent(ListagemLancamentos);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
