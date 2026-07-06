package ds;
public class Pilha {
  private Celula topo;
  private int    tam;
  // @{\it Opera\c{c}\~oes}@
  public Pilha () { // @{\it Cria uma Pilha vazia}@
    this.topo = null; this.tam = 0;
  }
  public void empilha (Object x) {
    EmpilhaOperacao.empilha (this, x);
  }
  public Object desempilha () throws Exception {
    if (this.vazia ())
      throw new Exception ("Erro: A pilha esta vazia");
    Object item = this.topo.item;
    this.topo = this.topo.prox;    
    this.tam--;
    return item;
  }
  public boolean vazia () {
    return (this.topo == null);
  }
  public int tamanho () {
    return this.tam;
  }

  Celula getTopo () {
    return this.topo;
  }

  void setTopo (Celula topo) {
    this.topo = topo;
  }

  void incrementarTamanho () {
    this.tam++;
  }
}
