package defpackage;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;

/* renamed from: eR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3820eR1 implements TextView.OnEditorActionListener {
    public final /* synthetic */ SearchView a;

    public C3820eR1(SearchView searchView) {
        this.a = searchView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        this.a.o();
        return true;
    }
}
