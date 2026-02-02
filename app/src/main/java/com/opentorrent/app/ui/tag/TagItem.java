/*
 * Copyright (C) 2021-2025 Yaroslav Pronin <proninyaroslav@mail.ru>
 *
 * This file is part of OpenTorrent.
 *
 * OpenTorrent is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * OpenTorrent is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with OpenTorrent.  If not, see <http://www.gnu.org/licenses/>.
 */

package com.opentorrent.app.ui.tag;

import androidx.annotation.NonNull;

import com.opentorrent.app.core.model.data.entity.TagInfo;

public record TagItem(@NonNull TagInfo info) {

    public boolean isSame(TagItem o) {
        return info.id == o.info.id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        TagItem tagItem = (TagItem) o;

        return info.equals(tagItem.info);
    }

    @NonNull
    @Override
    public String toString() {
        return "TagItem{" +
                "info=" + info +
                '}';
    }
}
