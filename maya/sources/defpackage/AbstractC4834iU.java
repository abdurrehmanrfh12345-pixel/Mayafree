package defpackage;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* renamed from: iU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4834iU extends BaseAdapter implements Filterable, InterfaceC7083rU {
    public boolean N;
    public boolean O;
    public Cursor P;
    public int Q;
    public C4332gU R;
    public C4583hU S;
    public C7333sU T;

    public abstract void a(View view, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.P;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C4332gU c4332gU = this.R;
                if (c4332gU != null) {
                    cursor2.unregisterContentObserver(c4332gU);
                }
                C4583hU c4583hU = this.S;
                if (c4583hU != null) {
                    cursor2.unregisterDataSetObserver(c4583hU);
                }
            }
            this.P = cursor;
            if (cursor != null) {
                C4332gU c4332gU2 = this.R;
                if (c4332gU2 != null) {
                    cursor.registerContentObserver(c4332gU2);
                }
                C4583hU c4583hU2 = this.S;
                if (c4583hU2 != null) {
                    cursor.registerDataSetObserver(c4583hU2);
                }
                this.Q = cursor.getColumnIndexOrThrow("_id");
                this.N = true;
                notifyDataSetChanged();
            } else {
                this.Q = -1;
                this.N = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract String c(Cursor cursor);

    public abstract View d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.N || (cursor = this.P) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.N) {
            return null;
        }
        this.P.moveToPosition(i);
        if (view == null) {
            ViewOnClickListenerC2088Ub2 viewOnClickListenerC2088Ub2 = (ViewOnClickListenerC2088Ub2) this;
            view = viewOnClickListenerC2088Ub2.W.inflate(viewOnClickListenerC2088Ub2.V, viewGroup, false);
        }
        a(view, this.P);
        return view;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [sU, android.widget.Filter] */
    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.T == null) {
            ?? filter = new Filter();
            filter.a = this;
            this.T = filter;
        }
        return this.T;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.N || (cursor = this.P) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.P;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.N && (cursor = this.P) != null && cursor.moveToPosition(i)) {
            return this.P.getLong(this.Q);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.N) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.P.moveToPosition(i)) {
            throw new IllegalStateException(AbstractC4244g8.j("couldn't move cursor to position ", i));
        }
        if (view == null) {
            view = d(viewGroup);
        }
        a(view, this.P);
        return view;
    }
}
