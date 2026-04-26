package main;

public class Node {
	public String kodeBuku;
	public String judulBuku;
	public String penulis;
	public Node next;
	
	public Node(String kodeBuku, String judulBuku, String penulis) {
		this.kodeBuku = kodeBuku;
		this.judulBuku = judulBuku;
		this.penulis = penulis;
		this.next = null;
	}
}
