package tests;
import static org.junit.Assert.*;

import java.util.Comparator;
import java.util.TreeSet;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import implementation.BinarySearchTree;
import implementation.KeyValuePair;
import implementation.TreeIsEmptyException;
import implementation.TreeIsFullException;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StudentTests {
	
	@Test
	public void testAddAndSize() throws TreeIsFullException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		
		assertEquals(0, tree.size());
		tree.add(50, "fifty");
		assertEquals(1, tree.size());
		tree.add(30, "thirty");
		tree.add(70, "seventy");
		assertEquals(3, tree.size());
	}
	
	@Test
	public void testToStringEmpty() {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		assertEquals("EMPTY TREE", tree.toString());
	}
	
	@Test
	public void testToStringSorted() throws TreeIsFullException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		tree.add(50, "A");
		tree.add(30, "B");
		tree.add(70, "C");
		tree.add(20, "D");
		assertEquals("{20:D}{30:B}{50:A}{70:C}", tree.toString());
	}
	
	@Test
	public void testFind() throws TreeIsFullException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		tree.add(50, "fifty");
		tree.add(30, "thirty");
		tree.add(70, "seventy");

		KeyValuePair<Integer, String> result = tree.find(30);
		assertEquals(Integer.valueOf(30), result.getKey());
		assertEquals("thirty", result.getValue());

		assertNull(tree.find(100));
	}

	@Test
	public void testFindEmptyTree() {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		assertNull(tree.find(50));
	}
	
	@Test
	public void testGetMinMax() throws TreeIsFullException, TreeIsEmptyException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		tree.add(50, "A");
		tree.add(30, "B");
		tree.add(70, "C");
		tree.add(20, "D");
		tree.add(80, "E");
		
		KeyValuePair<Integer, String> min = tree.getMinimumKeyValue();
		assertEquals(Integer.valueOf(20), min.getKey());
		
		KeyValuePair<Integer, String> max = tree.getMaximumKeyValue();
		assertEquals(Integer.valueOf(80), max.getKey());
	}
	
	@Test
	public void testDeleteLeaf() throws TreeIsFullException, TreeIsEmptyException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		tree.add(50, "A");
		tree.add(30, "B");
		tree.add(70, "C");
		
		assertEquals(3, tree.size());
		tree.delete(30);
		assertEquals(2, tree.size());
		assertNull(tree.find(30));
	}
	
	@Test
	public void testDeleteOneChild() throws TreeIsFullException, TreeIsEmptyException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		tree.add(50, "A");
		tree.add(30, "B");
		tree.add(20, "C");
		
		tree.delete(30);
		assertEquals(2, tree.size());
		assertNotNull(tree.find(20));
		assertNull(tree.find(30));
	}
	
	@Test
	public void testDeleteTwoChildren() throws TreeIsFullException, TreeIsEmptyException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		tree.add(50, "A");
		tree.add(30, "B");
		tree.add(70, "C");
		tree.add(60, "D");
		tree.add(80, "E");
		
		tree.delete(70);
		assertEquals(4, tree.size());
		assertNull(tree.find(70));
		assertNotNull(tree.find(60));
		assertNotNull(tree.find(80));
	}
	
	@Test
	public void testSubTreeInRange() throws TreeIsFullException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 20);
		tree.add(50, "A");
		tree.add(30, "B");
		tree.add(70, "C");
		tree.add(20, "D");
		tree.add(40, "E");
		tree.add(60, "F");
		tree.add(80, "G");
		
		BinarySearchTree<Integer, String> sub = tree.subTree(35, 75);
		assertEquals(4, sub.size());
		assertEquals("{40:E}{50:A}{60:F}{70:C}", sub.toString());
	}
	
	@Test
	public void testSubTreeEmptyRange() throws TreeIsFullException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		tree.add(50, "A");
		tree.add(30, "B");
		tree.add(70, "C");
		
		BinarySearchTree<Integer, String> sub = tree.subTree(55, 65);
		assertEquals(0, sub.size());
		assertEquals("EMPTY TREE", sub.toString());
	}
	
	@Test
	public void testGetLeavesValues() throws TreeIsFullException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		tree.add(50, "A");
		tree.add(30, "B");
		tree.add(70, "C");
		tree.add(20, "D");
		tree.add(40, "E");
		
		TreeSet<String> leaves = tree.getLeavesValues();
		assertEquals(3, leaves.size());
		assertTrue(leaves.contains("D"));
		assertTrue(leaves.contains("E"));
		assertTrue(leaves.contains("C"));
	}
	
	@Test(expected = TreeIsFullException.class)
	public void testTreeFull() throws TreeIsFullException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 3);
		tree.add(50, "A");
		tree.add(30, "B");
		tree.add(70, "C");
		tree.add(80, "D");
	}
	
	@Test
	public void testUpdateValue() throws TreeIsFullException, TreeIsEmptyException {
		Comparator<Integer> comp = Integer::compare;
		BinarySearchTree<Integer, String> tree = new BinarySearchTree<>(comp, 10);
		tree.add(50, "old");
		assertEquals(1, tree.size());
		
		tree.add(50, "new");
		assertEquals(1, tree.size());
		
		KeyValuePair<Integer, String> result = tree.find(50);
		assertEquals("new", result.getValue());
	}
}