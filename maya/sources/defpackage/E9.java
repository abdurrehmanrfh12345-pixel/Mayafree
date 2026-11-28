package defpackage;

import android.view.View;
import android.view.autofill.AutofillManager;

/* loaded from: classes.dex */
public final class E9 implements InterfaceC3151bm {
    public final View a;
    public final C4404gm b;
    public final AutofillManager c;

    public E9(View view, C4404gm c4404gm) {
        this.a = view;
        this.b = c4404gm;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.".toString());
        }
        this.c = autofillManager;
        view.setImportantForAutofill(1);
    }
}
