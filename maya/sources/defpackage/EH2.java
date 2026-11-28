package defpackage;

import android.app.Activity;
import android.content.Intent;

/* loaded from: classes.dex */
public final class EH2 extends MH2 {
    public final /* synthetic */ Intent a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ int c = 2;

    public EH2(Intent intent, Activity activity) {
        this.a = intent;
        this.b = activity;
    }

    @Override // defpackage.MH2
    public final void a() {
        Intent intent = this.a;
        if (intent != null) {
            this.b.startActivityForResult(intent, this.c);
        }
    }
}
