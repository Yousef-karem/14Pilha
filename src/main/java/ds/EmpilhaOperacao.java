package ds;

class EmpilhaOperacao {
  static void empilha (Pilha pilha, Object x) {
    Celula aux = pilha.getTopo ();

    pilha.setTopo (new Celula ());
    
    pilha.getTopo ().item = x;
    pilha.getTopo ().prox = aux;
    pilha.incrementarTamanho ();
  }
}
