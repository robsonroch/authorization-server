-- Seed ADMIN role and permissions and assign to user
-- Target DB: MySQL

SET @user_id = 'e785c3a7-3b96-4cdf-8cf2-a210deb8fbd3';
SET @role_name = 'ADMIN';

INSERT INTO roles (id, name, created_at, updated_at)
SELECT UUID(), @role_name, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE name = @role_name);

SELECT id INTO @role_id FROM roles WHERE name = @role_name LIMIT 1;

-- Define Admin permissions
CREATE TEMPORARY TABLE tmp_admin_permissions (name VARCHAR(150) NOT NULL);
INSERT INTO tmp_admin_permissions (name) VALUES
	('ADMIN_USERS_LIST'),
	('ADMIN_USERS_GET'),
	('ADMIN_USERS_ACTIVATE'),
	('ADMIN_USERS_DEACTIVATE'),
	('ADMIN_USERS_ASSIGN_ROLES'),
	('ADMIN_USERS_REMOVE_ROLES'),
	('ADMIN_USERS_ASSIGN_PERMISSIONS'),
	('ADMIN_USERS_REMOVE_PERMISSIONS'),
	('ADMIN_ROLES_LIST'),
	('ADMIN_ROLES_CREATE'),
	('ADMIN_ROLES_GET'),
	('ADMIN_ROLES_UPDATE'),
	('ADMIN_ROLES_DELETE'),
	('ADMIN_ROLES_LIST_PERMISSIONS'),
	('ADMIN_ROLES_ASSIGN_PERMISSION'),
	('ADMIN_ROLES_REMOVE_PERMISSION'),
	('ADMIN_PERMISSIONS_LIST'),
	('ADMIN_PERMISSIONS_CREATE'),
	('ADMIN_PERMISSIONS_GET'),
	('ADMIN_PERMISSIONS_UPDATE'),
	('ADMIN_PERMISSIONS_DELETE');

-- Insert permissions if not exists
INSERT INTO permissions (id, name, created_at, updated_at)
SELECT UUID(), p.name, NOW(), NOW()
FROM tmp_admin_permissions p
WHERE NOT EXISTS (SELECT 1 FROM permissions perm WHERE perm.name = p.name);

-- Link permissions to role
INSERT INTO role_permissions (role_id, permission_id)
SELECT @role_id, perm.id
FROM permissions perm
JOIN tmp_admin_permissions p ON p.name = perm.name
WHERE NOT EXISTS (
	SELECT 1 FROM role_permissions rp
	WHERE rp.role_id = @role_id AND rp.permission_id = perm.id
);

-- Assign role to user
INSERT INTO user_roles (user_id, role_id)
SELECT @user_id, @role_id
WHERE NOT EXISTS (
	SELECT 1 FROM user_roles ur WHERE ur.user_id = @user_id AND ur.role_id = @role_id
);

-- Optionally assign all admin permissions directly to user as well
INSERT INTO user_permissions (user_id, permission_id)
SELECT @user_id, perm.id
FROM permissions perm
JOIN tmp_admin_permissions p ON p.name = perm.name
WHERE NOT EXISTS (
	SELECT 1 FROM user_permissions up
	WHERE up.user_id = @user_id AND up.permission_id = perm.id
);

DROP TEMPORARY TABLE tmp_admin_permissions;
