interface Camera { 
    default void click(){
        System.out.println("Click Camera");
    }
    void record();
}

interface AdvancedCamera { 
    default void click(){
        System.out.println("AdvancedCamera Clicks");
    }    
    void zoomIn();
    void zoomOut();
}
class Phone implements AdvancedCamera, Camera{
    public void click(){
        Camera.super.click();
    }
    public void record(){System.out.println("Phone Recording Video");}
    public void zoomIn(){System.out.println("Phone Zoom-In Picture");}
    public void zoomOut(){System.out.println("Phone Zoom-Out Picture");}
}
class Demo{
    public static void main(String[] args) {
        Camera c=new Phone();
        c.click();
        
    }
}
