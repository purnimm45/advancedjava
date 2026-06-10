// package colors;
import java.beans.*;

public class ColorsBeansInfo extends SimpleBeanInfo {
    public PropertyDescriptor[] gPropertyDescriptors(){
        try{
            PropertyDescriptor rectangular = new PropertyDescriptor("rectangular",Colors.class);
            PropertyDescriptor[] pd = {rectangular};
            return pd;
        }
        catch(Exception e) {
            System.out.println("Exception caught." +e);
        }
        return null;
    }
    
}
