
export interface Departamento {
  id: number;
  nome: string;
  sigla: string;
  ativo: boolean;
  totalFuncionarios?: number;
}

export interface DepartamentoRequest {
  nome: string;
  sigla: string;
  ativo?: boolean;
}

export interface DepartamentoResponse extends Departamento {}
