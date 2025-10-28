import { Routes } from '@angular/router';
import {FuncionarioListComponent} from "./components/funcionario-list/funcionario-list.component";
import {FuncionarioFormComponent} from "./components/funcionario-form/funcionario-form.component";

export const routes: Routes = [
  { path: '', redirectTo: 'funcionario', pathMatch: 'full' },
  { path: 'funcionarios',component: FuncionarioListComponent },
  { path: 'funcionarios/novo', component: FuncionarioFormComponent },
  { path: 'funcionarios/:id', component: FuncionarioFormComponent  }

    { path: 'departamentos', loadComponent: () => import('./components/departamento-list/departamento-list.component').then(m => m.DepartamentoListComponent) },
    { path: 'departamentos/novo', loadComponent: () => import('./components/departamento-form/departamento-form.component').then(m => m.DepartamentoFormComponent) },
    { path: 'departamentos/:id', loadComponent: () => import('./components/departamento-form/departamento-form.component').then(m => m.DepartamentoFormComponent) },
];

