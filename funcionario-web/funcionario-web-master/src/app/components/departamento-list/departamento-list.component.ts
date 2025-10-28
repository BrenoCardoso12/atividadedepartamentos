
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { TagModule } from 'primeng/tag';
import { ToastModule } from 'primeng/toast';
import { MessageService } from 'primeng/api';
import { DepartamentoService } from '../../services/departamento.service';
import { DepartamentoResponse } from '../../models/departamento';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-departamento-list',
  standalone: true,
  imports: [CommonModule, TableModule, ButtonModule, TagModule, ToastModule, RouterModule],
  providers: [MessageService],
  templateUrl: './departamento-list.component.html',
  styleUrls: ['./departamento-list.component.css']
})
export class DepartamentoListComponent implements OnInit {
  lista: DepartamentoResponse[] = [];
  carregando = false;
  constructor(private service: DepartamentoService, private msg: MessageService) {}
  ngOnInit(): void { this.load(); }
  load() {
    this.carregando = true;
    this.service.listar().subscribe({
      next: res => { this.lista = res; this.carregando = false; },
      error: err => { this.msg.add({severity:'error', summary:'Erro', detail: err?.error?.message || 'Falha ao listar'}); this.carregando=false; }
    });
  }
  inativar(dep: DepartamentoResponse) {
    this.service.inativar(dep.id).subscribe({
      next: _ => { this.msg.add({severity:'success', summary:'Ok', detail:'Departamento inativado'}); this.load(); },
      error: err => { this.msg.add({severity:'error', summary:'Erro', detail: err?.error?.message || 'Falha ao inativar'}); }
    });
  }
}
