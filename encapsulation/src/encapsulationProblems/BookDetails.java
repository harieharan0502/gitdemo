package encapsulationProblems;

public class BookDetails extends Book{

	public static void main(String[] args) {
		
		BookDetails b=new BookDetails();
		b.setBookId(001);
		b.setBookName("White Nights");
		b.setAuthor("Fyodor Dostoyevsky");
		System.out.println(b.getBookId());
		System.out.println(b.getBookName());
		System.out.println(b.getAuthor());
	}

}
