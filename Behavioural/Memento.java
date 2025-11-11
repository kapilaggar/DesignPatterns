/*
 Externalize state of an object without compromising the Encapsulation
 State can be used latter for Undo/redo operations
 */
import java.util.Stack;

// Originator
class Editor{
    String content;

    void write(String content){
        this.content = content;
    }

    String getContent(){
        return content;
    }

    EditorMemento save(){
        return new EditorMemento(this.content);
    }

    void restore(EditorMemento memento){
        this.content = memento.getContent();
    }
}

// Memento
class EditorMemento{
    String content;

    String getContent(){
        return content;
    }

    EditorMemento(String content){
        this.content = content;
    }   
}

// Caretaker

class Caretaker{
    Stack<EditorMemento> stack;

    Caretaker(){
        stack = new Stack<>();
    }

    void save(EditorMemento memento){
        stack.push(memento);
    }

    EditorMemento undo(){
        stack.pop();
        return stack.peek();
    }

}

public class Memento{
    public static void main(String args[]){
        // Editor e = new Editor();
        // e.write("HI");
        // e.write("Hello");
        // System.out.println(e.getContent());

        Editor editor = new Editor();
        Caretaker caretaker = new Caretaker();

        editor.write("HI");
        caretaker.save(editor.save());

        editor.write("HELLO");
        caretaker.save(editor.save());
        System.out.println("Before - " + editor.getContent());

        EditorMemento data = caretaker.undo();
        editor.restore(data);
        System.out.println("After Undo - " + editor.getContent());

    }
}
