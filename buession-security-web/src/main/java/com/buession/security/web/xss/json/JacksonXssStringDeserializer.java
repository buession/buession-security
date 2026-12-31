/*
 * Licensed to the Apache Software Foundation (ASF) under one or more contributor license agreements.
 * See the NOTICE file distributed with this work for additional information regarding copyright ownership.
 * The ASF licenses this file to you under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under the License is
 * distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and limitations under the License.
 *
 * =========================================================================================================
 *
 * This software consists of voluntary contributions made by many individuals on behalf of the
 * Apache Software Foundation. For more information on the Apache Software Foundation, please see
 * <http://www.apache.org/>.
 *
 * +-------------------------------------------------------------------------------------------------------+
 * | License: http://www.apache.org/licenses/LICENSE-2.0.txt 										       |
 * | Author: Yong.Teng <webmaster@buession.com> 													       |
 * | Copyright @ 2013-2026 Buession.com Inc.														       |
 * +-------------------------------------------------------------------------------------------------------+
 */
package com.buession.security.web.xss.json;

import com.buession.core.validator.Validate;
import com.buession.security.web.xss.Policy;
import com.buession.security.web.xss.factory.CleanXssFactory;
import com.buession.security.web.xss.factory.EscapeXssFactory;
import com.buession.security.web.xss.factory.XssFactory;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.annotation.JacksonStdImpl;
import tools.jackson.databind.deser.jdk.StringDeserializer;

/**
 *
 *
 * @author Yong.Teng
 * @since 6.0.0
 */
@JacksonStdImpl
public class JacksonXssStringDeserializer extends StringDeserializer {

	private final Policy policy;

	public JacksonXssStringDeserializer(Policy policy) {
		this.policy = policy;
	}

	@Override
	public String deserialize(JsonParser parser, DeserializationContext context) throws JacksonException {
		String str = super.deserialize(parser, context);

		if(Validate.isNotEmpty(str)){
			if(Policy.ESCAPE == policy){
				XssFactory xssFactory = new EscapeXssFactory();
				return xssFactory.handle(str);
			}else if(Policy.CLEAN == policy){
				XssFactory xssFactory = new CleanXssFactory();
				return xssFactory.handle(str);
			}
		}

		return str;
	}

}
