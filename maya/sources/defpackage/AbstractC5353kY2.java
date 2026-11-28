package defpackage;

import androidx.compose.ui.graphics.a;

/* renamed from: kY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5353kY2 {
    public static C1854Rv0 a;

    public static AbstractC0089Av2 a(Class cls) {
        try {
            return (AbstractC0089Av2) cls.getDeclaredConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Cannot create an instance of " + cls, e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("Cannot create an instance of " + cls, e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        }
    }

    public static final InterfaceC0216Cb1 b(InterfaceC0216Cb1 interfaceC0216Cb1, float f) {
        return (f == 1.0f && f == 1.0f) ? interfaceC0216Cb1 : a.b(interfaceC0216Cb1, f, f, 0.0f, 0.0f, 0.0f, null, false, 131068);
    }
}
