import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Map;

class RepeatRunner {
    private RepeatRunner() {
    }

    static void run(Object target, Map<Class<?>, Object> values) throws Exception {
        for (Method method : target.getClass().getDeclaredMethods()) {
            int modifiers = method.getModifiers();
            Repeat repeat = method.getAnnotation(Repeat.class);
            if (repeat == null || repeat.value() <= 0
                    || !(Modifier.isProtected(modifiers) || Modifier.isPrivate(modifiers))) {
                continue;
            }

            if (!method.trySetAccessible()) {
                throw new Exception("Не удалось получить доступ к " + method.getName());
            }

            Class<?>[] types = method.getParameterTypes();
            Object[] arguments = new Object[types.length];
            for (int index = 0; index < types.length; index++) {
                Object value = values.get(types[index]);
                if (value == null) {
                    throw new Exception("Не задан аргумент типа " + types[index].getTypeName()
                            + " для метода " + method.getName());
                }
                arguments[index] = value;
            }

            for (int count = 0; count < repeat.value(); count++) {
                method.invoke(target, arguments);
            }
        }
    }
}
