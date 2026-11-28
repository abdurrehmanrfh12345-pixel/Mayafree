package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* renamed from: e91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3748e91 extends AbstractC8968z10 {
    public final int c0;
    public final int d0;
    public T81 e0;
    public U81 f0;

    public C3748e91(Context context, boolean z) {
        super(context, z);
        if (1 == AbstractC3498d91.a(context.getResources().getConfiguration())) {
            this.c0 = 21;
            this.d0 = 22;
        } else {
            this.c0 = 22;
            this.d0 = 21;
        }
    }

    @Override // defpackage.AbstractC8968z10, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        L81 l81;
        int i;
        int pointToPosition;
        int i2;
        if (this.e0 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i = headerViewListAdapter.getHeadersCount();
                l81 = (L81) headerViewListAdapter.getWrappedAdapter();
            } else {
                l81 = (L81) adapter;
                i = 0;
            }
            U81 item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = pointToPosition - i) < 0 || i2 >= l81.getCount()) ? null : l81.getItem(i2);
            U81 u81 = this.f0;
            if (u81 != item) {
                P81 p81 = l81.N;
                if (u81 != null) {
                    this.e0.d(p81, u81);
                }
                this.f0 = item;
                if (item != null) {
                    this.e0.g(p81, item);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.c0) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.d0) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (L81) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (L81) adapter).N.c(false);
        return true;
    }

    public void setHoverListener(T81 t81) {
        this.e0 = t81;
    }

    @Override // defpackage.AbstractC8968z10, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
