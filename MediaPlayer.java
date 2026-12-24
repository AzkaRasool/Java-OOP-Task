interface MediaPlayer extends CRUD{

int VALUE=89;
void play();
void pause();

default void dis(){
System.out.println("Parent class");
doo();
}
default int hell(){
	return 1;
}

private void doo(){
System.out.println("Private method");
}
}