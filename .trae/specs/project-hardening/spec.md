# 项目健壮性与体验提升 规范

## Why
经过全面代码审查，项目存在多处影响功能正确运行和用户体验的问题：有 `@Param` 误用导致参数绑定失败、Thymeleaf 语法错误、废弃代码引用不存在的模板、密码修改未验证旧密码等安全隐患、多处空指针风险，以及代码命名不规范等问题。需要系统性修复以提升项目稳定性和可维护性。

## What Changes
- 修复 BackController 中 `@Param` 误用（应使用 `@RequestParam`），解除通知删除功能异常
- 修复 back/course/selectcourse.html 中 Thymeleaf 三元表达式语法错误
- 删除 FrontController 中指向不存在模板的废弃方法
- 为密码修改功能增加旧密码验证，修复安全漏洞
- 为 StudentController、ClassController 增加空指针保护
- 删除 FrontController 中无意义的 `javax.sound.midi.Soundbank` 导入
- 修正 LoginController 中 `admin_useranme` 拼写错误
- 修正 TeacherController 中方法命名错误（addStudent → addTeacher 等）
- 删除 StuController 中冗余 import
- 提取 `newList()` 公共方法消除代码重复
- 修正 TeacherDao 中 `quertyTeacherByID` 拼写错误
- 优化 application.yml 安全配置（弱密码提示）

## Impact
- Affected specs: 无（本项目首个规范）
- Affected code:
  - `src/main/java/com/zby/demo/controller/back/BackController.java`
  - `src/main/java/com/zby/demo/controller/front/FrontController.java`
  - `src/main/java/com/zby/demo/controller/front/StuController.java`
  - `src/main/java/com/zby/demo/controller/back/StudentController.java`
  - `src/main/java/com/zby/demo/controller/back/TeacherController.java`
  - `src/main/java/com/zby/demo/controller/back/ClassController.java`
  - `src/main/java/com/zby/demo/controller/LoginController.java`
  - `src/main/java/com/zby/demo/dao/TeacherDao.java`
  - `src/main/resources/mapper/TeacherMapper.xml`
  - `src/main/resources/templates/back/course/selectcourse.html`
  - `src/main/resources/templates/back/course/list.html`
  - `src/main/resources/application.yml`

## ADDED Requirements

### Requirement: 通知删除参数绑定正确
系统 SHALL 使用 `@RequestParam` 注解正确接收前端传来的 `deleteall` 参数，确保通知删除功能正常工作。

#### Scenario: 管理员删除通知
- **WHEN** 管理员在公告管理页面勾选通知并点击删除
- **THEN** 系统正确接收删除参数并删除对应通知记录

### Requirement: 密码修改需验证旧密码
系统 SHALL 在修改密码时验证用户输入的旧密码是否与数据库中当前密码一致，不一致则拒绝修改。

#### Scenario: 正确旧密码修改成功
- **WHEN** 用户输入正确的旧密码和新密码
- **THEN** 系统验证通过并更新密码

#### Scenario: 错误旧密码修改失败
- **WHEN** 用户输入的旧密码与当前密码不一致
- **THEN** 系统拒绝修改并提示"旧密码错误"

### Requirement: 空指针安全保护
系统 SHALL 对所有可能返回 null 的数据库查询结果进行 null 检查后再访问其属性。

#### Scenario: 查询不存在的学生
- **WHEN** 系统查询一个已被删除的学生ID
- **THEN** 系统安全地处理 null 结果，不抛出 NullPointerException

### Requirement: 课程选课详情页面正常渲染
系统 SHALL 正确渲染课程选课详情页面中学生的总评成绩。

#### Scenario: 查看课程选课学生
- **WHEN** 管理员查看某个课程的选课学生列表
- **THEN** 页面正确显示每个学生的总评成绩，格式化为一位小数，无成绩时显示"-"

## MODIFIED Requirements

### Requirement: 前端教师路由（原 FrontController）
FrontController 中 `toFrontIndex()` 和 `toSelectCourse()` 方法引用了不存在的模板路径（`front/index`、`front/selectcourse`），实际模板路径为 `front/student/index` 和 `front/student/selectcourse`，由 StuController 处理。**删除**这两个废弃方法。

**Migration**: 无需迁移，前端页面实际由 StuController 正确路由。

### Requirement: 教师控制器方法命名（原 TeacherController）
将 TeacherController 中从 StudentController 复制粘贴后遗留的错误方法名修正：
- `addStudent` → `addTeacher`
- `deleteStudent` → `deleteTeacher`
- `updateStudent` → `updateTeacher`
- `resetStudentPassword` → `resetTeacherPassword`

### Requirement: TeacherDao 方法名拼写修正
将 `TeacherDao.quertyTeacherByID` 修正为 `queryTeacherByID`，同步修正 TeacherMapper.xml 中的 select id。

## REMOVED Requirements

### Requirement: FrontController 无意义导包
**Reason**: `import javax.sound.midi.Soundbank;` 是无关的音频库导入，属于复制粘贴遗留。
**Migration**: 直接删除该行，不影响任何功能。
