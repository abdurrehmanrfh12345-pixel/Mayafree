package defpackage;

import android.content.Context;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: fS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4073fS implements InterfaceC2073Ty {
    public final Object a;
    public volatile Object b;

    public C4073fS() {
        this.a = new CopyOnWriteArraySet();
    }

    @Override // defpackage.InterfaceC2073Ty
    public InterfaceC6223o20 create(int i) {
        if (((String) this.b) != null) {
            return null;
        }
        try {
            return new E10(G10.h((Context) this.a));
        } catch (Throwable th) {
            String simpleName = th.getClass().getSimpleName();
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            this.b = AbstractC1564Pa2.p0(160, AbstractC1564Pa2.s0("dtln " + simpleName + ": " + message).toString());
            return null;
        }
    }

    @Override // defpackage.InterfaceC2073Ty
    public String getEngine() {
        return "dtln128";
    }

    @Override // defpackage.InterfaceC2073Ty
    public String getUnavailable() {
        return (String) this.b;
    }

    public C4073fS(Context context) {
        this.a = context.getApplicationContext();
    }
}
