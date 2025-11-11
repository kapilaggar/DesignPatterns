/*
 * Used where we want to handover the task of execution and object to someone else
 * like waiter takes order and give it to cook
 * or same code need to be executed multiple times 
 */


interface  CommandInterface{
    void execute();
    void undo();
}

class WriteCommand implements CommandInterface{
    Editor editor;
    String data;
    String prev;

    WriteCommand(Editor editor, String data){
        this.editor = editor;
        this.data = data;
    }

    public void execute(){
        System.out.println("WriteCommand - Preparing for Execute");
        System.out.println("WriteCommand - Performing Execute");
        prev = this.editor.getContent();
        this.editor.write(data);
        System.out.println(this.editor.getContent());
        System.out.println("WriteCommand - Operation Execute performed");
    }

    public void undo(){
        System.out.println("WriteCommand - Preparing for Undo");
        System.out.println("WriteCommand - Performing Undo");
        this.editor.setContent(prev);
        System.out.println(this.editor.getContent());
        System.out.println("WriteCommand - Operation Undo performed");
    }
}


class DeleteCommand implements CommandInterface{

    Editor editor;
    String prev;
    DeleteCommand(Editor editor){
        this.editor = editor;
    }

    public void execute(){
        System.out.println("DeleteCommand - Preparing for Execute");
        prev = this.editor.getContent();
        this.editor.delete(prev.length());
        System.out.println(this.editor.getContent());
        System.out.println("DeleteCommand - Performing Execute");
        System.out.println("DeleteCommand - Operation Execute performed");
    }

    public void undo(){
        System.out.println("DeleteCommand - Preparing for Undo");
        this.editor.setContent(prev);
        System.out.println(this.editor.getContent());
        System.out.println("DeleteCommand - Performing Undo");
        System.out.println("DeleteCommand - Operation Undo performed");
    }
}


class Editor {

    String data;
    public String getContent(){
        return this.data;
    }

    public void setContent(String data){
         this.data = data;
    }

    public void write(String data){
        this.data += data;
    }

    public void delete(int count){
        this.data = this.data.substring(0,this.data.length()-count);
    }
}

class CommandExecutor {

    CommandInterface command;
    public void setCommand(CommandInterface command){
        this.command = command; 
    }

    public void execute(){
        command.execute();
    }
    
    public void undo(){
        command.undo();
    }
}

public class Command {
    public static void main(String[] args) {
        Editor editor = new Editor();
        editor.setContent("Happy");

        CommandInterface writeCommand = new WriteCommand(editor, "Birthday");
        CommandInterface deleteCommmand  = new DeleteCommand(editor);

        CommandExecutor executor = new CommandExecutor();
        executor.setCommand(writeCommand);
        executor.execute();
        executor.undo();

        executor.setCommand(deleteCommmand);
        executor.execute();
        executor.undo();
    }
}
