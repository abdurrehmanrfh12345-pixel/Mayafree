package defpackage;

import java.util.function.BiFunction;

/* renamed from: cr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3423cr1 implements BiFunction {
    public final /* synthetic */ int a;

    public /* synthetic */ C3423cr1(int i) {
        this.a = i;
        switch (i) {
            case 1:
                return;
            default:
                C0384Dr1 c0384Dr1 = C0384Dr1.V;
                return;
        }
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return (Integer) C0384Dr1.V.j(obj, obj2);
            default:
                return Integer.valueOf(((Integer) obj2).intValue() + ((Integer) obj).intValue());
        }
    }
}
