package br.edu.fateczl.Pilha;

import br.edu.fateczl.Pilha.No;

public class Pilha<T> {

	No<T> topo;
	
	public boolean isEmpty() {
		
		if(topo == null) {
			return true;
		}
		return false;
		
	}
	
	public void push(T e) {
		No<T> elemento = new No<>();
		elemento.dado = e;
		elemento.proximo = topo;
		topo = elemento;
	}
	
	public T pop()throws Exception {
		
		if(isEmpty()) {
			throw new Exception("A pilha esta vazia.");
		}else {
			T valor = topo.dado;
			topo = topo.proximo;
			return valor;
		}
	}
	
	public T top()throws Exception {
		
		if(isEmpty()) {
			throw new Exception("A pilha está vazia");
		}else {
			T aux = topo.dado;
			return aux;
		}
		
	}
	
	public int tamanho() {
		int count = 0;
		
		if(!isEmpty()) {
			No<T> aux = topo;
			while(aux != null) {
				aux = aux.proximo;
				count++;
			}
			
		}
		
		return count;
	}
	
	
	@Override
	public String toString(){
		StringBuffer buffer = new StringBuffer();
		
		No<T> aux  = topo;
		buffer.append("Topo -> ");
		while(aux != topo) {
			buffer.append(aux.dado);
			if(aux.proximo != null) {
				buffer.append(" | ");
			}
			aux = aux.proximo;
		}
		buffer.append(" <- Base");
		return buffer.toString();
		
	}
	
	
}
