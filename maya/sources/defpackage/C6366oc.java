package defpackage;

import android.view.ActionMode;
import android.view.View;

/* renamed from: oc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6366oc implements InterfaceC6905ql2 {
    public final View a;
    public ActionMode b;
    public final C4911in1 c;
    public int d;

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, in1] */
    public C6366oc(View view) {
        this.a = view;
        C8461x c8461x = new C8461x(this, 7);
        WF1 wf1 = WF1.e;
        ?? obj = new Object();
        obj.a = c8461x;
        obj.b = wf1;
        obj.c = null;
        obj.d = null;
        obj.e = null;
        obj.f = null;
        this.c = obj;
        this.d = 2;
    }

    public final void a(WF1 wf1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04) {
        C4911in1 c4911in1 = this.c;
        c4911in1.b = wf1;
        c4911in1.c = interfaceC0439Ef0;
        c4911in1.e = interfaceC0439Ef03;
        c4911in1.d = interfaceC0439Ef02;
        c4911in1.f = interfaceC0439Ef04;
        ActionMode actionMode = this.b;
        if (actionMode != null) {
            actionMode.invalidate();
            return;
        }
        this.d = 1;
        this.b = C7154rl2.a.b(this.a, new C0631Gb0(c4911in1), 1);
    }
}
