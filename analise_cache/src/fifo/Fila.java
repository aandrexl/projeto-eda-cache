package fifo;

import java.util.NoSuchElementException;

public class Fila<K> {

    private int head;
    private int tail;
    private int size;
    private K[] corpo;

    @SuppressWarnings("unchecked")
    public Fila(int capacidade) {
        this.head = -1;
        this.tail = -1;
        this.corpo = (K[]) new Object[capacidade];
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public boolean isFull() {
        return this.size == this.corpo.length;
    }

    public void addLast(K key) {
        if (isEmpty()) {
            this.head = 0;
        }

        if (!isFull()) {
            this.size++;
        }

        this.tail = (this.tail + 1) % this.corpo.length;
        this.corpo[this.tail] = key;
    }

    public K removeFirst() {
        if (isEmpty()) throw new NoSuchElementException();

        K r = this.corpo[this.head];
        if (this.size == 1) {
            this.head = -1;
            this.tail = -1;

        } else {
            this.head = (this.head + 1) % this.corpo.length;
        }

        this.size--;

        return r;
    }

    public K getFirst() {
        if (isEmpty()) throw new NoSuchElementException();
        return this.corpo[this.head];
    }

    public K getLast() {
        if (isEmpty()) throw new NoSuchElementException();
        return this.corpo[this.tail];
    }

    public String toString() {
        String r = "";

        int aux = this.head;
        for (int i = 0; i < this.size; i++) {
            if (i == this.size - 1) {
                r += this.corpo[aux];
            } else {
                r += this.corpo[aux] + ", ";
            }
            aux = (aux += 1) % this.corpo.length;
        }

        return r;
    }

    public int size() {
        return this.size;
    }
}

