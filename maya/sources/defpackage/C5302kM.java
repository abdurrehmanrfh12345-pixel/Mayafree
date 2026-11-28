package defpackage;

import java.util.Collections;

/* renamed from: kM, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C5302kM implements UD1 {
    public static final C5302kM b = new C5302kM(0);
    public static final C5302kM c = new C5302kM(1);
    public final /* synthetic */ int a;

    public /* synthetic */ C5302kM(int i) {
        this.a = i;
    }

    @Override // defpackage.UD1
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.emptySet();
            default:
                return null;
        }
    }
}
