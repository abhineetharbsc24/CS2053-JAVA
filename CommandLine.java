// Display all command-line arguments.

class CommandLine {
public static void main(String args[]) {
System.out.println("the number of arguments are "+ args.length);
for(int i=0; i<args.length; i++)
System.out.println("args[" + i + "]: " + args[i]);
}
}