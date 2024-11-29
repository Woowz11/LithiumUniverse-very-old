package woowz.lithiumuniverse.lu.hack;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Private {
    public static Logger L = LogUtils.getLogger();

    /*Получить приватную переменную*/
    public static <T> T Get(Object Comp, String ValueName, Class<T> fieldType){
        try {
            Field ClassField = Comp.getClass().getDeclaredField(ValueName);
            ClassField.setAccessible(true);
            Object value = ClassField.get(Comp);
            if (fieldType.isPrimitive()) {
                if(fieldType.getName().equals("boolean")) {
                    return (T)(Boolean)value;
                } else if (fieldType.getName().equals("long")) {
                    return (T)(Long)value;
                } else if (fieldType.getName().equals("int")) {
                    return (T)(Integer)value;
                }
                return fieldType.cast(value);
            } else {
                return fieldType.cast(value);
            }
        } catch (NoSuchFieldException | IllegalAccessException e){
            L.error("Can't get private ("+fieldType.getName()+") value"+e.getMessage());
            return null;
        }
    }

    /*Установить приватную переменную*/
    public static <T> void Set(Object Comp, String ValueName, T Value){
        try {
            Field ClassField = Comp.getClass().getDeclaredField(ValueName);
            ClassField.setAccessible(true);
            ClassField.set(Comp,Value);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            L.error("Can't set private ("+Value.getClass().getName()+") value"+e.getMessage());
        }
    }

    /*Вызвать приватную функцию*/
    public static void Run(Object Comp, String VoidName, Object[] Args){
        try {
            Method privateMethod = Comp.getClass().getDeclaredMethod(VoidName, String[].class);
            privateMethod.setAccessible(true);
            privateMethod.invoke(Comp, (Object) Args);
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            L.error("Can't run private void " + VoidName + ": " + e.getMessage());
        }
    }
    public static void Run(Object Comp, String VoidName){
        Run(Comp,VoidName,null);
    }

    /*Вызывать приватную функцию с возвратом*/
    public static Object RunReturn(Object Comp, String VoidName, Object[] Args){
        try {
            Method privateMethod = Comp.getClass().getDeclaredMethod(VoidName, String[].class);
            privateMethod.setAccessible(true);
            Object result = privateMethod.invoke(Comp, (Object) Args);
            return result;
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            L.error("Can't run private void (with return) " + VoidName + ": " + e.getMessage());
        }
        return null;
    }

    /*public static ResourceLocation ResourceLocationwithCustomNamespace(String Namespace, String Path){
        try {
            Class<?> resourceLocationClass = ResourceLocation.class;
            Method createUntrustedMethod = resourceLocationClass.getDeclaredMethod("createUntrusted", String.class, String.class);
            createUntrustedMethod.setAccessible(true);
            ResourceLocation result = (ResourceLocation) createUntrustedMethod.invoke(null, Namespace, Path);
            return result;
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
            WP.LogError("Can't get ResourceLocation ("+Path+") from ("+Namespace+") " + e.getMessage());
        }
        return null;
    }*/
}
