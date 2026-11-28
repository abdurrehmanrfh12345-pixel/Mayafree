package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;

/* renamed from: aR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2818aR1 implements TextWatcher {
    public final /* synthetic */ SearchView N;

    public C2818aR1(SearchView searchView) {
        this.N = searchView;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        SearchView searchView = this.N;
        Editable text = searchView.f0.getText();
        searchView.L0 = text;
        boolean isEmpty = TextUtils.isEmpty(text);
        searchView.t(!isEmpty);
        int i4 = 8;
        if (searchView.K0 && !searchView.D0 && isEmpty) {
            searchView.k0.setVisibility(8);
            i4 = 0;
        }
        searchView.m0.setVisibility(i4);
        searchView.p();
        searchView.s();
        charSequence.toString();
        searchView.getClass();
    }
}
