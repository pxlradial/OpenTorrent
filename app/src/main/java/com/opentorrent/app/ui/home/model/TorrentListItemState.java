/*
 * Copyright (C) 2025 Yaroslav Pronin <proninyaroslav@mail.ru>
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

package com.opentorrent.app.ui.home.model;

import androidx.annotation.NonNull;

import com.opentorrent.app.core.model.data.TorrentInfo;
import com.opentorrent.app.ui.home.TorrentListItem;

import java.util.List;

public sealed interface TorrentListItemState permits TorrentListItemState.Initial, TorrentListItemState.Loaded {
    record Initial() implements TorrentListItemState {
    }

    record Loaded(@NonNull List<TorrentListItem> list) implements TorrentListItemState {
    }
}
