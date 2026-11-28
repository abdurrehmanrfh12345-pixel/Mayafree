package androidx.work;

import android.content.Context;
import defpackage.C3022bF2;
import defpackage.C7063rP;
import defpackage.C7363sb1;
import defpackage.InterfaceC4449gx0;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC4449gx0 {
    static {
        C7363sb1.t("WrkMgrInitializer");
    }

    @Override // defpackage.InterfaceC4449gx0
    public final List a() {
        return Collections.emptyList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        r2 = r5.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        if (defpackage.C3022bF2.t != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
    
        defpackage.C3022bF2.t = defpackage.AbstractC3523dF2.b(r2, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        defpackage.C3022bF2.s = defpackage.C3022bF2.t;
     */
    @Override // defpackage.InterfaceC4449gx0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context) {
        C7363sb1.m().getClass();
        C7063rP c7063rP = new C7063rP();
        synchronized (C3022bF2.u) {
            try {
                C3022bF2 c3022bF2 = C3022bF2.s;
                if (c3022bF2 != null && C3022bF2.t != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return C3022bF2.l(context);
    }
}
