import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class BSTMap <K extends Comparable<K>,V> implements Map61B<K,V> {
    private class BST{
        public K key;
        public V value;
        public BST left;
        public BST right;

        public BST(K key,V value){
            this.key=key;
            this.value=value;
            left=null;
            right=null;
        }
    }

    BST Tree;
    int size;

    public BSTMap(){
        Tree=null;
        size=0;
    }

    private BST put(K key,V value,BST T){
        if(T==null){
            size++;
            return new BST(key,value);
        }
        int cmp=key.compareTo(T.key);
        if(cmp<0)
            T.left=put(key,value,T.left);
        else if(cmp>0)
            T.right=put(key,value,T.right);
        else
            T.value=value;
        return T;
    }

    @Override
    public void put(K key,V value){
        Tree=put(key,value,Tree);
    }

    private V get(K key,BST T){
        if(T==null)
            return null;
        int cmp=key.compareTo(T.key);
        if(cmp<0)
            return get(key,T.left);
        else if(cmp>0)
            return get(key,T.right);
        else
            return  T.value;
    }

    @Override
    public V get(K key) {
        return get(key,Tree);
    }

    private boolean containsKey(K key,BST T){
        if(T==null)
            return false;
        int cmp=key.compareTo(T.key);
        if(cmp<0)
            return containsKey(key,T.left);
        else if(cmp>0)
            return containsKey(key,T.right);
        else
            return true;
    }

    @Override
    public boolean containsKey(K key) {
        return containsKey(key,Tree);
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        Tree=null;
        size=0;
    }

    private Set keySet(BST T){
        if(T==null)
            return Set.of();
        Set<K> ret=new HashSet<K>();
        ret.add(T.key);
        ret.addAll(keySet(T.left));
        ret.addAll(keySet(T.right));
        return ret;
    }

    @Override
    public Set keySet(){
        return Set.of(keySet(Tree));
    }

    private V remove(K key,BST T){
        if(T==null)
            return null;
        int cmp=key.compareTo(T.key);
        if(cmp<0)
            return remove(key,T.left);
        else if(cmp>0)
            return remove(key,T.right);
        else{
            V ret=T.value;
            T=null;
            size--;
            return ret;
        }
    }

    @Override
    public V remove(K key) {
        return remove(key,Tree);
    }

    @Override
    public Iterator iterator() {
        throw new UnsupportedOperationException();
    }

    private String printInOrder(BST T){
        if(T==null)
            return "";
        return printInOrder(T.left)+T.value+printInOrder(T.right);
    }

    public String printInOrder(){
        return printInOrder(Tree);
    }
}
