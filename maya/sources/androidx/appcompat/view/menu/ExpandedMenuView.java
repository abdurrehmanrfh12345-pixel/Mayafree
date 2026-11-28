package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import defpackage.C0556Fi1;
import defpackage.O81;
import defpackage.U81;

/* loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements O81, AdapterView.OnItemClickListener {
    public static final int[] N = {R.attr.background, R.attr.divider};

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0556Fi1 r = C0556Fi1.r(context, attributeSet, N, R.attr.listViewStyle, 0);
        TypedArray typedArray = (TypedArray) r.P;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(r.k(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(r.k(1));
        }
        r.v();
    }

    @Override // defpackage.O81
    public final boolean a(U81 u81) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        throw null;
    }
}
