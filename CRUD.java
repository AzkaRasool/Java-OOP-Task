@FunctionalInterface
interface CRUD{

int y=67;
void greet();
//void hello();

default void displ(){
System.out.println("Child  class");
}
}