package implementation;

import java.util.Comparator;
import java.util.TreeSet;

public class BinarySearchTree<K, V> {
	/*
	 * You may not modify the Node class and may not add any instance nor static
	 * variables to the BinarySearchTree class.
	 */
	private class Node {
		private K key;
		private V value;
		private Node left, right;

		private Node(K key, V value) {
			this.key = key;
			this.value = value;
		}
	}

	private Node root;
	private int treeSize, maxEntries;
	private Comparator<K> comparator;

	public BinarySearchTree(Comparator<K> comparator, int maxEntries) {
		if(comparator == null || maxEntries < 1) throw new IllegalArgumentException("Invalid params");
		this.comparator = comparator;
		this.maxEntries = maxEntries;
	}

	public BinarySearchTree<K, V> add(K key, V value) throws TreeIsFullException {
		if(key == null || value == null) throw new IllegalArgumentException("Illegal Key or Value");
		if(isFull()) throw new TreeIsFullException("Full!");
		root = addRec(key, value, root);
		return this;
	}
	private Node addRec(K key, V value, Node root) {
		if(root == null) {
			treeSize++;
			return new Node(key, value);
		}
		
		int comparison = comparator.compare(key, root.key);
		if(comparison < 0) {
			root.left = addRec(key, value, root.left);
		} else if(comparison > 0) {
			root.right = addRec(key, value, root.right);
		} else {
			root.value = value;
		}
		return root;
	}
	public String toString() {
		if(root == null) {
			return "EMPTY TREE";
		}
		StringBuilder sb = new StringBuilder();
		stringRec(root, sb);
		return sb.toString();
	}
	private void stringRec(Node root, StringBuilder sb) {
		if(root == null) return;
		stringRec(root.left, sb);
		sb.append("{").append(root.key).append(":").append(root.value).append("}");
		stringRec(root.right, sb);
	}

	/* Provided: */
	public boolean isEmpty() {
		return root == null;
	}

	/* Provided: */
	public int size() {
		return treeSize;
	}

	/* Provided: */
	public boolean isFull() {
		return treeSize == maxEntries;
	}

	public KeyValuePair<K, V> getMinimumKeyValue() throws TreeIsEmptyException {
		if(root == null) throw new TreeIsEmptyException("Tree is empty");
		return getMin(root);
	}
	private KeyValuePair<K, V> getMin(Node root) {
		if(root.left == null) return new KeyValuePair<K, V>(root.key, root.value);
		return getMin(root.left);
	}
	public KeyValuePair<K, V> getMaximumKeyValue() throws TreeIsEmptyException {
		if(root == null) throw new TreeIsEmptyException("Tree is empty");
		return getMax(root);
	}
	private KeyValuePair<K, V> getMax(Node root) {
		if(root.right == null) return new KeyValuePair<K, V>(root.key, root.value);
		return getMax(root.right);
	}
	public KeyValuePair<K, V> find(K key) {
		if(key == null) throw new IllegalArgumentException("Key Can't be null");
		if(root == null) return null;
		return findRec(key, root);
	}
	private KeyValuePair<K, V> findRec(K key, Node root) {
		if(root == null) return null;
		int comparison = this.comparator.compare(key, root.key);
		if(comparison == 0) return new KeyValuePair<K,V>(root.key, root.value);
		else if(comparison < 0) return findRec(key, root.left);
		else return findRec(key, root.right);
	}

	public BinarySearchTree<K, V> delete(K key) throws TreeIsEmptyException {
		if(key == null) throw new IllegalArgumentException("Key Cannot Be Null");
		if(root == null) throw new TreeIsEmptyException("Tree's Empty");
		root = deleteRec(key, root);
		return this;
	}
	private Node deleteRec(K key, Node root) {
		if(root == null) return null;
		int comparison = this.comparator.compare(key, root.key);
		if(comparison < 0) {
			root.left = deleteRec(key, root.left);
		} else if (comparison > 0) {
			root.right = deleteRec(key, root.right);
		} else {
			treeSize--;
			if(root.left == null && root.right == null) {
				return null;
			} else if(root.left == null) {
				return root.right;
			} else if(root.right == null) {
				return root.left;
			} else {
				KeyValuePair<K,V> min = getMin(root.right);
				root.key = min.getKey();
				root.value = min.getValue();
				root.right = deleteRec(min.getKey(), root.right);
				treeSize++;
			}
		}
		return root;
	}

	public void processInorder(Callback<K, V> callback) {
		if(callback == null) throw new IllegalArgumentException("Callback cannot be null");
		inOrder(root, callback);
	}
	private void inOrder(Node root, Callback<K, V> callback) {
		if(root == null) return;
		inOrder(root.left, callback);
		callback.process(root.key, root.value);
		inOrder(root.right, callback);
	}
	
	private int calculateSize(Node root) {
		if(root == null) return 0;
		return 1 + calculateSize(root.left) + calculateSize(root.right);
	}
	public BinarySearchTree<K, V> subTree(K lowerLimit, K upperLimit) {
		if(lowerLimit == null || upperLimit == null) throw new IllegalArgumentException("Limits must not be null!");
		if(comparator.compare(lowerLimit, upperLimit) > 0) throw new IllegalArgumentException("Limits must be valid!");
		BinarySearchTree<K,V> newTree = new BinarySearchTree<K,V>(comparator, maxEntries);
		newTree.root = recHelper(root, lowerLimit, upperLimit);
		newTree.treeSize = calculateSize(newTree.root);
		return newTree;
 	}
	
	private Node recHelper(Node root, K lowerLimit, K upperLimit) {
		if(root == null) {
			return null;
		}
		int cmpLower = comparator.compare(root.key, lowerLimit);
		int cmpUpper = comparator.compare(root.key, upperLimit);
		if(cmpLower < 0) return recHelper(root.right, lowerLimit, upperLimit);
		if(cmpUpper > 0) return recHelper(root.left, lowerLimit, upperLimit);

		Node newNode = new Node(root.key, root.value);
		newNode.left = recHelper(root.left, lowerLimit, upperLimit);
		newNode.right = recHelper(root.right, lowerLimit, upperLimit);
		
		return newNode;
	}

	public TreeSet<V> getLeavesValues() {
		TreeSet<V> ans = new TreeSet<>();
		leaves(root, ans);
		return ans;
	}
	private void leaves(Node root, TreeSet<V> ans) {
		if(root == null) return;
		if(root.left == null && root.right == null) ans.add(root.value);
		leaves(root.left, ans);
		leaves(root.right, ans);
	}
}
