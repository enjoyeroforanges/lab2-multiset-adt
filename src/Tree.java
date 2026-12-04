import java.util.ArrayList;
import java.util.Random;
public class Tree {
    // We recommend attempting this class last, as it hasn't been scaffolded for your team.
    // Even if your team doesn't have time to implement this class, it is a useful exercise
    // to think about how you might split up the work to get the Tree and TreeMultiSet
    // implemented.
    private int root;
    private ArrayList<Tree> children = new ArrayList<Tree>();

    public boolean contains(int item){
        if (isEmpty()){
            return false;
        }
        else if (root == item){
            return true;
        }
        else{
            for (var child : children){
                if(child.contains(item)) {return true;}
            }
            return false;
        }
    }

    public int size(){
        if (isEmpty()){
            return 0;
        }
        else if (children.isEmpty()){
            return 1;
        }
        else{
            int count = 1;
            for (var child: children){
                count += child.size();
            }
            return count;
        }
    }

    public boolean isEmpty(){
        return children.isEmpty() && root == 0;
    }

    public void setRoot(int val){
        root = val;
    }

    public int getRoot(){
        return root;
    }

    public void addChild(Tree tree){
        children.add(tree);
    }

    public int count(int item){
        if (isEmpty()){
            return 0;
        }
        else{
            int tot = 0;
            if (root == item){
                ++tot;
            }
            for (var x : children){
                tot += x.count(item);
            }
            return tot;
        }
    }

    public void insert(int item){
        /*
        if tree is empty, make root item
        if tree has root but no subtrees, make new tree with item and make it a subtree of this one
        otherwise, randomly select [1,3]. if 3, make new tree with item as subtree of this one
        otherwise, randomly choose a subtree and recursively insert item
         */
        if (root == 0){
            root = item;
        }
        else if (children.isEmpty()){
            Tree tmp = new Tree();
            tmp.setRoot(item);
            addChild(tmp);
        }
        else{
            Random rand = new Random();
            int val = rand.nextInt(4);
            if (val == 3){
                Tree tmp = new Tree();
                tmp.setRoot(item);
                addChild(tmp);
            }
            else{
                val = rand.nextInt(children.size());
                children.get(val).insert(item);
            }
        }
    }

    protected ArrayList<Tree> getChildren(){
        return children;
    }

    public boolean insertChild(int item, int parent){
        if (isEmpty()){
            return false;
        }
        else if (root == parent){
            Tree tmp = new Tree();
            tmp.setRoot(item);
            return true;
        }
        else{
            for (var kid : children){
                if (kid.insertChild(item, parent)) {
                    return true;
                }
            }
            return false;
        }
    }

    public boolean deleteItem(int item){
        if (isEmpty()){
            return false;
        }
        else if (root == item){
            deleteRoot();
            return true;
        }
        else{
            for (var child: children){
                if (child.deleteItem(item)){
                    if (child.isEmpty()){
                        children.remove(child);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    private void deleteRoot(){
        // Pre: children is non-empty
        if (children.isEmpty()){
            root = 0;
        }
        else {
            // promote first added and inherit children
            Tree promoted = children.getFirst();
            root = promoted.getRoot();
            ArrayList<Tree> kids = promoted.getChildren();
            for (var kid : kids){
                addChild(kid);
            }
            children.remove(promoted);
        }
    }


}
