/*
 * Copyright (C) 2018-2025 Yaroslav Pronin <proninyaroslav@mail.ru>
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

package com.opentorrent.app.ui.detailtorrent;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.opentorrent.app.ui.detailtorrent.pages.TorrentDetailsInfoFragment;
import com.opentorrent.app.ui.detailtorrent.pages.TorrentDetailsStateFragment;
import com.opentorrent.app.ui.detailtorrent.pages.files.TorrentsDetailsFilesFragment;
import com.opentorrent.app.ui.detailtorrent.pages.peers.TorrentDetailsPeersFragment;
import com.opentorrent.app.ui.detailtorrent.pages.pieces.TorrentDetailsPiecesFragment;
import com.opentorrent.app.ui.detailtorrent.pages.trackers.TorrentDetailsTrackersFragment;

public class DetailPagerAdapter extends FragmentStateAdapter {
    @ViewPager2.OffscreenPageLimit
    public static final int NUM_FRAGMENTS = Page.values().length;

    public enum Page {
        INFO(0),
        STATE(1),
        FILES(2),
        TRACKERS(3),
        PEERS(4),
        PIECES(5);

        public final int position;

        Page(int position) {
            this.position = position;
        }

        public static Page fromPosition(int position) {
            var enumValues = Page.class.getEnumConstants();
            if (enumValues == null) {
                throw new IllegalArgumentException("Unknown position: " + position);
            }
            for (var ev : enumValues) {
                if (ev.position == position) {
                    return ev;
                }
            }
            throw new IllegalArgumentException("Unknown position: " + position);
        }
    }

    public DetailPagerAdapter(Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        var page = Page.fromPosition(position);
        return switch (page) {
            case INFO -> TorrentDetailsInfoFragment.newInstance();
            case STATE -> TorrentDetailsStateFragment.newInstance();
            case FILES -> TorrentsDetailsFilesFragment.newInstance();
            case TRACKERS -> TorrentDetailsTrackersFragment.newInstance();
            case PEERS -> TorrentDetailsPeersFragment.newInstance();
            case PIECES -> TorrentDetailsPiecesFragment.newInstance();
        };
    }

    @Override
    public int getItemCount() {
        return NUM_FRAGMENTS;
    }
}
