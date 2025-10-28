
import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { InputTextModule } from 'primeng/inputtext';
import { ButtonModule } from 'primeng/button';
import { CheckboxModule } from 'primeng/checkbox';
import { ToastModule } from 'primeng/toast';
import { MessageService } from 'primeng/api';
import { ActivatedRoute, Router } from '@angular/router';
import { DepartamentoRequest, DepartamentoResponse } from '../../models/departamento';
import { DepartamentoService } from '../../services/departamento.service';

@Component({
  selector: 'app-departamento-form',
  standalone: true,
  imports: [CommonModule, FormsModule, InputTextModule, ButtonModule, CheckboxModule, ToastModule],
  providers: [MessageService],
  templateUrl: './departamento-form.component.html',
  styleUrls: ['./departamento-form.component.css']
})
export class DepartamentoFormComponent implements OnInit {
  id?: number;
  modelo: DepartamentoRequest = { nome: '', sigla: '', ativo: true };
  carregando = false;
  constructor(private service: DepartamentoService, private route: ActivatedRoute, private router: Router, private msg: MessageService) {}
  ngOnInit(): void {
    const idParam = this.route.snapshot.paramMap.get('id');
    if (idParam) {
      this.id = +idParam;
      this.service.listar().subscribe({
        next: list => {
          const d = list.find(x => x.id === this.id);
          if (d) this.modelo = { nome: d.nome, sigla: d.sigla, ativo: d.ativo };
        }
      });
    }
  }
  salvar() {
    this.carregando = true;
    const obs = this.id ? this.service.atualizar(this.id, this.modelo) : this.service.criar(this.modelo);
    obs.subscribe({
      next: _ => { this.msg.add({severity:'success', summary:'Ok', detail:'Salvo com sucesso'}); this.router.navigate(['/departamentos']); },
      error: err => { this.msg.add({severity:'error', summary:'Erro', detail: err?.error?.message || 'Falha ao salvar'}); this.carregando=false; }
    });
  }
}
