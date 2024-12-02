package woowz.lithiumuniverse.lu.hack;

import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Private {
    public static Logger L = LogUtils.getLogger();

    public static Class<?>[] GetClassFromArgs(Object... Args){
        Class<?>[] result = new Class<?>[Args.length];
        for(int i = 0; i < Args.length; i++){
            result[i] = Args[i].getClass();
        }
        return result;
    }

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
            L.error("Can't get private value ({}): {} [{}]", fieldType.getName(), e.getMessage(), e.toString());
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
            L.error("Can't set private value ({}): {} [{}]", Value.getClass().getName(), e.getMessage(), e.toString());
        }
    }

    /*Вызвать приватную функцию*/
    public static Object Run(Object Comp, String VoidName, Object... Args){
        try {
            Method privateMethod = Comp.getClass().getDeclaredMethod(VoidName,Args.length==0?null:GetClassFromArgs(Args));
            privateMethod.setAccessible(true);
            return privateMethod.invoke(Comp,Args.length==0?null:Args);
        } catch (NoSuchMethodException e) {
            L.error("Can't run private void ({}): <NOT FOUND> {} [{}]", VoidName, e.getMessage(), e.toString());
        } catch (IllegalAccessException e){
            L.error("Can't run private void ({}): <NOT HAS ACCESS> {} [{}]", VoidName, e.getMessage(), e.toString());
        } catch (InvocationTargetException e){
            L.error("Can't run private void ({}): <NEED READ...> {} [{}]", VoidName, e.getMessage(), e.toString());
        }
        return null;
    }

    /*Вызвать приватную функцию (с суперами)*/
    public static Object RunWithSuper(Object Comp, String VoidName, Object... Args){
        try {
            Method privateMethod = FindSuperMethod(Comp.getClass(),VoidName, Args);
            privateMethod.setAccessible(true);
            return privateMethod.invoke(Comp,Args.length==0?null:Args);
        } catch (NoSuchMethodException e) {
            L.error("Can't run private void <SUPER> ({}): <NOT FOUND> {} [{}]", VoidName, e.getMessage(), e.toString());
        } catch (IllegalAccessException e){
            L.error("Can't run private void <SUPER> ({}): <NOT HAS ACCESS> {} [{}]", VoidName, e.getMessage(), e.toString());
        } catch (InvocationTargetException e){
            L.error("Can't run private void <SUPER> ({}): <NEED READ...> {} [{}]", VoidName, e.getMessage(), e.toString());
        }
        return null;
    }
    private static Method FindSuperMethod(Class<?> clazz, String VoidName, Object... Args) throws NoSuchMethodException{
        try{
            return clazz.getDeclaredMethod(VoidName,Args.length==0?null:GetClassFromArgs(Args));
        } catch (NoSuchMethodException e){
            Class<?> sup = clazz.getSuperclass();
            if(sup != null){
                return FindSuperMethod(sup,VoidName,Args);
            }else{
                throw e;
            }
        }
    }
}
