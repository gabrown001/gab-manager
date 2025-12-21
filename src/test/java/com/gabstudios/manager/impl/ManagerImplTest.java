/*****************************************************************************************
 *
 * Copyright 2019 Gregory Brown. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not
 * use this file except in compliance with the License. You may obtain a copy of
 * the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations under
 * the License.
 *
 *****************************************************************************************
 */

package com.gabstudios.manager.impl;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.gabstudios.manager.Manageable;
import com.gabstudios.manager.ManageableExistsException;
import com.gabstudios.manager.Manager;
import com.gabstudios.manager.ManagerClosedException;

/**
 * Test class for the <code>Manager</code>
 *
 * @author Gregory Brown (sysdevone)
 */
public class ManagerImplTest {

    Manager<MockManageableImpl> _manager;

    @BeforeEach
    public void setup() {
        this._manager = new ManagerImpl<MockManageableImpl>();
    }

    @Test
    public void testCreateChildWithClassKey() {
        Assertions.assertTrue(this._manager != null);
        final String className = "com.gabstudios.manager.impl.MockManageableImpl";
        try {
            final Manageable child = this._manager.create(MockManageableImpl.class);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof ManageableImpl);
            Assertions.assertTrue(className.equals(child.getKey()));

        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }
    }

    @Test
    public void testCreateChildWithClassNameKey() {
        Assertions.assertTrue(this._manager != null);

        final String className = "com.gabstudios.manager.impl.ManageableImpl";

        try {
            final Manageable child = this._manager.create(className);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof ManageableImpl);
            Assertions.assertTrue(className.equals(child.getKey()));
        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }
    }

    @Test
    public void testCreateChildWithKeyAndClass() {
        Assertions.assertTrue(this._manager != null);

        final String key = "test-mock-o";

        try {
            final Manageable child = this._manager.create(key, MockManageableImpl.class);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof ManageableImpl);
            Assertions.assertTrue(key.equals(child.getKey()));
        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }
    }

    @Test
    public void testCreateChildWithKeyAndClassName() {
        Assertions.assertTrue(this._manager != null);

        final String key = "test-mock-o";
        final String className = "com.gabstudios.manager.impl.ManageableImpl";

        try {
            final Manageable child = this._manager.create(key, className);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof ManageableImpl);
            Assertions.assertTrue(key.equals(child.getKey()));
        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }
    }

    @Test
    public void testManagerCreation() {
        Assertions.assertTrue(this._manager != null);
    }

    @Test
    public void testManagerToString() {
        Assertions.assertTrue(this._manager.toString() != null);
    }

    @Test
    public void testGetChildWithClassNameKey() {

        Assertions.assertTrue(this._manager != null);

        final String className = "com.gabstudios.manager.impl.MockManageableImpl";

        try {
            this._manager.create(className);

            final String key = MockManageableImpl.class.getName();
            final Manageable child = this._manager.get(key);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child.getKey().equals(key));
            Assertions.assertTrue(child instanceof ManageableImpl);
        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }

    }

    @Test
    public void testGetChildWithKey() {

        Assertions.assertTrue(this._manager != null);

        final String key = "test-mock-o";
        final String className = "com.gabstudios.manager.impl.ManageableImpl";

        try {
            this._manager.create(key, className);

            final Manageable child = this._manager.get(key);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child.getKey().equals(key));
            Assertions.assertTrue(child instanceof ManageableImpl);
        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        }

    }

    @Test
    public void testManagerClose() {
        this._manager.close();

        try {
            final String className = "com.gabstudios.manager.impl.ManageableImpl";
            boolean isFound = this._manager.containsChild(className);
            System.out.println("isFound=" + isFound);
            Assertions.fail();
        } catch (ManagerClosedException e) {
            Assertions.assertTrue(true);
        }

        try {
            final String className = "com.gabstudios.manager.impl.ManageableImpl";
            MockManageableImpl child = this._manager.create(className, className);
            System.out.println("Child=" + child);
            Assertions.fail();
        } catch (ManageableExistsException e) {
            Assertions.fail();
        } catch (ManagerClosedException e) {
            Assertions.assertTrue(true);
        }

        try {
            final String className = "com.gabstudios.manager.impl.ManageableImpl";
            MockManageableImpl child = this._manager.create(className, MockManageableImpl.class);
            System.out.println("Child=" + child);
            Assertions.fail();
        } catch (ManageableExistsException e) {
            Assertions.fail();
        } catch (ManagerClosedException e) {
            Assertions.assertTrue(true);
        }

        try {
            MockManageableImpl child = this._manager.create(MockManageableImpl.class);
            System.out.println("Child=" + child);
            Assertions.fail();
        } catch (ManageableExistsException e) {
            Assertions.fail();
        } catch (ManagerClosedException e) {
            Assertions.assertTrue(true);
        }

        try {
            final String className = "com.gabstudios.manager.impl.ManageableImpl";
            this._manager.closeChild(className);
            Assertions.fail();
        } catch (ManagerClosedException e) {
            Assertions.assertTrue(true);
        }

        try {
            final String className = "com.gabstudios.manager.impl.ManageableImpl";
            this._manager.get(className);
            Assertions.fail();
        } catch (ManagerClosedException e) {
            Assertions.assertTrue(true);
        }

        try {
            this._manager.getChildCount();
            Assertions.fail();
        } catch (ManagerClosedException e) {
            Assertions.assertTrue(true);
        }

        // test getKeys()
        try {
            this._manager.getKeys();
            Assertions.fail();
        } catch (ManagerClosedException e) {
            Assertions.assertTrue(true);
        }

        // test isClose().
        boolean isClosed = this._manager.isClosed();
        Assertions.assertTrue(isClosed);

        // test repeated close();
        try {
            this._manager.close();
            Assertions.fail();
        } catch (ManagerClosedException e) {
            Assertions.assertTrue(true);
        }
    }

    @Test
    public void testClose2() {
        Assertions.assertTrue(this._manager != null);
        // final String className = "com.gabstudios.manager.BaseManageable";
        try {
            Manageable child = this._manager.create("c1", MockManageableImpl.class);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof MockManageableImpl);
            Assertions.assertTrue("c1".equals(child.getKey()));

            child = this._manager.create("c2", MockManageableImpl.class);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof MockManageableImpl);
            Assertions.assertTrue("c2".equals(child.getKey()));

            child = this._manager.create("c3", MockManageableImpl.class);
            Assertions.assertTrue(child != null);
            Assertions.assertTrue(child instanceof MockManageableImpl);
            Assertions.assertTrue("c3".equals(child.getKey()));

            int count = this._manager.getChildCount();
            Assertions.assertTrue(count == 3);

        } catch (final ManageableExistsException e) {
            Assertions.fail(e.toString());
        } catch (final Exception e) {
            e.printStackTrace();
            Assertions.fail(e.toString());
        }

        try {
            this._manager.close();
            Assertions.assertTrue(this._manager.isClosed());
        } catch (final ManagerClosedException e) {
            e.printStackTrace();
            Assertions.fail(e.toString());
        } catch (final Exception e) {
            e.printStackTrace();
            Assertions.fail("Unexpected Error when calling manager.close()- " + e.toString());
        }
    }
}
