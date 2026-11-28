package androidx.profileinstaller;

import android.content.Context;
import defpackage.AbstractC4266gD1;
import defpackage.InterfaceC4449gx0;
import defpackage.RunnableC4731i40;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC4449gx0 {
    @Override // defpackage.InterfaceC4449gx0
    public final List a() {
        return Collections.emptyList();
    }

    @Override // defpackage.InterfaceC4449gx0
    public final Object b(Context context) {
        AbstractC4266gD1.a(new RunnableC4731i40(20, this, context.getApplicationContext()));
        return new Object();
    }
}
