/*
 * Copyright 2019 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.convert;

import walkingkooka.Cast;
import walkingkooka.collect.list.SemiColonStringList;

import java.util.List;

/**
 * A Converter that handles converting a CSV {@link String} to a {@link SemiColonStringList}.
 */
final class ConverterTextToCollectionListSemiColonStringList<C extends ConverterContext> extends ConverterTextToCollectionList<SemiColonStringList, String, C> {

    /**
     * Type safe instance getter
     */
    static <C extends ConverterContext> ConverterTextToCollectionListSemiColonStringList<C> instance() {
        return Cast.to(INSTANCE);
    }

    /**
     * Singleton
     */
    private final static ConverterTextToCollectionListSemiColonStringList<?> INSTANCE = new ConverterTextToCollectionListSemiColonStringList<>();

    private ConverterTextToCollectionListSemiColonStringList() {
        super();
    }

    @Override
    Class<SemiColonStringList> targetType() {
        return SemiColonStringList.class;
    }

    @Override
    public Object parseText(final String text,
                            final Class<?> type,
                            final C context) {
        return SemiColonStringList.parse(text);
    }

    @Override
    Class<String> elementType() {
        throw new UnsupportedOperationException();
    }

    @Override
    SemiColonStringList toImmutableCollection(final List<String> mutableCollection) {
        throw new UnsupportedOperationException();
    }
}
