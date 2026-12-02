/*-
 * #%L
 * DookuG
 * %%
 * Copyright (C) 2023 - 2025 i-Cell Mobilsoft Zrt.
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * 
 *      http://www.apache.org/licenses/LICENSE-2.0
 * 
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */
package hu.icellmobilsoft.dookug.api.url;

/**
 * Template related REST url path storage
 *
 * @author mate.biro
 * @since 2.2.0
 */
public class TemplatePath extends ServicePath {

    /**
     * Private constructor to prevent instantiation
     */
    private TemplatePath() {
    }

    /**
     * {@value #TEST_DOCUMENT_STORED_TEMPLATE}
     */
    public static final String TEST_DOCUMENT_STORED_TEMPLATE = TEST_DOCUMENT + STORED_TEMPLATE;

    /**
     * {@value #TEST_DOCUMENT_STORED_TEMPLATE_GROUP}
     */
    public static final String TEST_DOCUMENT_STORED_TEMPLATE_GROUP = TEST_DOCUMENT + STORED_TEMPLATE_GROUP;

    /**
     * {@value #PARAM_NAME}
     */
    public static final String PARAM_NAME = "name";

    /**
     * {@value #PARAM_LANGUAGE}
     */
    public static final String PARAM_LANGUAGE = "language";

    /**
     * {@value #PARAM_VALIDITY_START}
     */
    public static final String PARAM_VALIDITY_START = "validityStart";

    /**
     * {@value #PARAM_VALIDITY_END}
     */
    public static final String PARAM_VALIDITY_END = "validityEnd";

    /**
     * {@value #PARAM_SORT}
     */
    public static final String PARAM_SORT = "sort";
}
