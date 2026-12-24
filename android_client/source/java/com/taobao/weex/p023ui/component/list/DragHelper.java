package com.taobao.weex.p023ui.component.list;

import androidx.recyclerview.widget.RecyclerView;
import com.taobao.weex.p023ui.component.WXComponent;

/* compiled from: r8-map-id-b4716a25f9920722ba6f2d7f7c6f40e43a654927e8ebe1c489894a7bc6a88ab4 */
/* loaded from: classes.dex */
interface DragHelper {
    boolean isDragExcluded(RecyclerView.ViewHolder viewHolder);

    boolean isDraggable();

    boolean isLongPressDragEnabled();

    void onDragEnd(WXComponent wXComponent, int i, int i2);

    void onDragStart(WXComponent wXComponent, int i);

    void onDragging(int i, int i2);

    void setDragExcluded(RecyclerView.ViewHolder viewHolder, boolean z);

    void setDraggable(boolean z);

    void setLongPressDragEnabled(boolean z);

    void startDrag(RecyclerView.ViewHolder viewHolder);
}
