package poo.util2;

import java.util.*;

public final class Array {

	// classe di utilit� sugli array numerici monodimensionali
	private Array() {
	}

	public static int ricercaLineare(int[] a, int x) {
		// ritorna l'indice di x in a, o -1 se la ricerca fallisce
		for (int i = 0; i < a.length; ++i)
			if (a[i] == x)
				return i;
		return -1;
	}// ricercaLineare

	public static int ricercaBinaria(int[] a, int x) {
		int inf = 0, sup = a.length - 1, med = -1;
		boolean trovato = false;
		while (inf <= sup && !trovato) {
			med = (inf + sup) / 2;
			if (a[med] == x)
				trovato = true;
			else if (a[med] > x)
				sup = med - 1;
			else
				inf = med + 1;
		}
		if (trovato)
			return med;
		return -1;
	}

	public static void selectionSort(int[] a) {
		for (int j = a.length - 1; j > 1; --j) {
			int iMax = 0;
			for (int i = 1; i <= j; ++i)
				if (a[i] > a[iMax])
					iMax = i;
			int park = a[iMax];
			a[iMax] = a[j];
			a[j] = park;
		}
	}// selectionSort
		// inserire per esercizio altri metodi di servizio ricorrenti e overloaded, es:
		// ricerca binaria su array di int e di double
		// altri metodi di ordinamento, su array di int o di double
		// etc.

	public static void selectionSort(Comparable[] a) {
		for (int j = a.length - 1; j > 1; --j) {
			int iMax = 0;
			for (int i = 1; i <= j; ++i)
				if (a[i].compareTo(a[iMax]) > 0)
					iMax = i;
			Comparable park = a[iMax];
			a[iMax] = a[j];
			a[j] = park;
		}
	}// selection

	public static void bubbleSort(Comparable[] v) {
		int ius = 0;// inizializzazione fittizia
		for (int j = v.length - 1; j > 0; j = ius) {
			int scambi = 0;
			for (int i = 0; i < j; i++)
				if (v[i].compareTo(v[i + 1]) > 0) {
					// scambia v[i] con v[i+1]
					Comparable park = v[i];
					v[i] = v[i + 1];
					v[i + 1] = park;
					scambi++;
					ius = i;// indice ultimo scambio
				}
			if (scambi == 0)
				break;
		} // for esterno
	}// bubbleSort

	public static <T extends Comparable<? super T>> int ricercaBinaria(Vector<T> v, T x) {
		int inf = 0;
		int sup = v.size() - 1;
		while (inf <= sup) {
			int med = (inf + sup) / 2;
			if (v.get(med).equals(x))
				return med;
			if (v.get(med).compareTo(x) > 0)
				sup = med - 1;
			else {
				inf = med + 1;
			}
		}
		return -1;

	}// ricercaBinaria

	public static <T extends Comparable<? super T>> void insertionSort(T[] v) {

		for (int i = 0; i < v.length; i++) {
			T x = v[i];
			int j = i;
			while (j > 0 && v[j - 1].compareTo(x) > 0) {
				v[j] = v[j - 1];
				j--;
			}
			v[j] = x;
		}
	}// insertionSort

	public static void main(String[] args) {
		Integer[] v = { 6, 2, 7, 4, 5, 1, 7, 2, 9 };
		insertionSort(v);
		System.out.println(Arrays.toString(v));
	}// main

	public static <T extends Comparable<? super T>> void BubbleSort(T[] v) {
		boolean flag = true;
		while (flag) {
			int c = 0;
			for (int i = 0; i < v.length - 1; i++) {
				T x = v[i];
				T y = v[i + 1];

				if (x.compareTo(y) > 0) {
					v[i] = y;
					v[i + 1] = x;
					c++;
				}
			}
			if (c == 0) {
				flag = false;
				break;
			}
		}
	}// bubbleSort

	public static <T extends Comparable<? super T>> int RicercaDicotomica(T[] array, T v) {
		return RicercaDicotomica(array, 0, array.length - 1, v);
	}

	private static <T extends Comparable<? super T>> int RicercaDicotomica(T[] array, int p, int r, T v) {
		if (p > r)
			return -1;
		if (v.compareTo(array[p]) < 0 || v.compareTo(array[r]) > 0)
			return -1;
		int q = (p + r) / 2;
		if (array[q].equals(v))
			return q;
		else if (v.compareTo(array[q]) > 0) {
			return RicercaDicotomica(array, q + 1, r, v);
		} else {
			return RicercaDicotomica(array, p, q - 1, v);
		}
	}

	public static <T extends Comparable<? super T>> void SelectionSort(T[] v) {
		for (int i = 0; i < v.length - 1; i++) {
			T x = v[i]; // elemento selezionato
			T y = v[i + 1]; // minimo sottosequenza
			int jj = i + 1;
			for (int j = i + 1; j < v.length; j++) {
				if (v[j].compareTo(y) < 0) {
					y = v[j];
					jj = j;
				}
			}
			if (y.compareTo(x) < 0) {
				v[i] = y;
				v[jj] = x;
			}
			System.out.println(java.util.Arrays.toString(v));
		}
	}// selectionSort

	/*
	 * algoritmo di ricerca binaria su un array di tipo T dotato di confronto
	 * (compare to) , ed un elemento x da cercare oppure passando un comparatore di
	 * elementi di tipo t non necessariamente dotato del confronto
	 */

	public static <T> void insertionSort(T[] a, Comparator<? super T> c) {
		for (int i = 0; i < a.length; i++) {
			T x = a[i];
			int j = i;
			System.out.println(java.util.Arrays.toString(a));
			while (j > 0 && c.compare(a[j - 1], x) > 0) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = x;
		}
	}

	public static <T extends Comparable<? super T>> void MergeSort(T[] v) {
		MergeSort(v, 0, v.length - 1);
	}

	private static <T extends Comparable<? super T>> void MergeSort(T[] v, int inf, int sup) {
		if (inf < sup) {
			int med = (inf + sup) / 2;
			MergeSort(v, inf, med);
			MergeSort(v, med + 1, sup);
			merge(v, inf, med, sup);
		}
	}

	@SuppressWarnings("unchecked")
	private static <T extends Comparable<? super T>> void merge(T[] v, int inf, int med, int sup) {
		T[] aux = (T[]) new Comparable[sup - inf + 1];
		int i = inf, j = med + 1, k = 0;
		while (i <= med && j <= sup) {
			if (v[i].compareTo(v[j]) < 0) {
				aux[k] = v[i];
				i++;
				k++;
			} else {
				aux[k] = v[j];
				j++;
				k++;
			}
		} // gestione residuo
		while (i <= med) {
			aux[k] = v[i];
			i++;
			k++;
		}
		while (j <= sup) {
			aux[k] = v[j];
			j++;
			k++;
		}
		for (k = 0; k < aux.length; k++) {
			v[inf + k] = aux[k];
		}
	}// merge

	public static <T extends Comparable<? super T>> void heapSort(T[] v) {
		// creazione e caricamento dell'heap di supporto
		Heap<T> heap = new Heap<>(v.length);
		for (int i = 0; i < v.length; i++) {
			heap.add(v[i]);
		}
		// svuotamento heap
		int i = 0;// prossimo elemento vuoto di v
		while (heap.size() > 0) {
			v[i] = heap.remove();
			i++;
		}
	}
	/*
	 * public static int[] MergeSort(int[] v) { return MergeSort(v, 0, v.length -
	 * 1); }
	 * 
	 * private static int[] MergeSort(int[] v, int i, int s) { if (v.length <= 2) {
	 * Sort(v); return v; } else { int m = (i + s) / 2; int[] v1 = MergeSort(v, i,
	 * m); int[] v2 = MergeSort(v, m + 1, s); v = Merge(v1, v2); return v; } }
	 * 
	 * private static void Sort(int[] v) { if (v.length > 2) { throw new
	 * IllegalArgumentException(); } else { if (v[0] > v[1]) { int a = v[0]; v[0] =
	 * v[1]; v[1] = a; } } }
	 * 
	 * private static int[] Merge(int[] a, int[] b) { int[] s = new int[a.length +
	 * b.length];
	 * 
	 * int i = 0; int j = 0; int k = 0; while (i < a.length && j < b.length) { if
	 * (a[i] < b[j]) { s[k] = a[i]; i++; k++; } else if (a[i] > b[j]) { s[k] = b[j];
	 * j++; k++; } else if (a[i] == b[j]) { s[k] = a[i]; k++; i++; s[k] = b[j]; k++;
	 * j++; } } if (i >= a.length) { while (j < b.length) { s[k] = b[j]; k++; j++; }
	 * } if (j >= b.length) { while (i < a.length) { s[k] = a[i]; k++; i++; } }
	 * return s; }
	 */
}// Array