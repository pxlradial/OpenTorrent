/*
 * Copyright (C) 2020-2025 Yaroslav Pronin <proninyaroslav@mail.ru>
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

package com.opentorrent.app.ui.log;

import androidx.annotation.NonNull;

import com.opentorrent.app.core.logger.Logger;

class LogSourceFactory {
    private final Logger logger;

    public LogSourceFactory(@NonNull Logger logger) {
        this.logger = logger;
    }

    public LogDataSource create() {
        return new LogDataSource(logger);
    }
}
