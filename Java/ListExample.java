import javax.swing.*; 
public class ListExample { 
public static void main(String[] args) { 
JFrame frame = new JFrame("JList Example"); 
frame.setSize(300, 200); 
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
String[] languages = {"Java", "Python", "C++", "JavaScript"}; 
JList<String> list = new JList<>(languages); 
list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); 
JScrollPane scrollPane = new JScrollPane(list); 
frame.add(scrollPane); 
frame.setVisible(true); 
} 
} 
