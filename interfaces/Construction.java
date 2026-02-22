package interfaces;

public interface Construction {
    abstract void buyMaterials();
    abstract void layFoundation();
    default void constructRooms(){
        System.out.println("Built rooms");
    }
}

class House implements Construction{

    @Override
    public void buyMaterials() {

    }

    @Override
    public void layFoundation() {

    }
}