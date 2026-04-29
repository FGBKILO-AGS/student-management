# Checklist

## Task 1: BackController @Param 修复
- [x] BackController.java 中不再导入 `org.apache.ibatis.annotations.Param`
- [x] BackController.java 中导入了 `org.springframework.web.bind.annotation.RequestParam`
- [x] `deleteNotices` 方法参数使用 `@RequestParam("deleteall")` 而非 `@Param`
- [x] 项目编译通过

## Task 2: Thymeleaf 语法错误修复
- [x] `back/course/selectcourse.html` 第38行三元表达式语法正确
- [x] 总评成绩列在有值时正确格式化显示，无值时显示"-"
- [x] 页面正常渲染不报错

## Task 3: FrontController 废弃代码清理
- [x] `import javax.sound.midi.Soundbank;` 已删除
- [x] `toFrontIndex()` 方法已删除
- [x] `toSelectCourse()` 方法已删除
- [x] 项目编译通过，前端学生页面仍可通过 StuController 正常访问

## Task 4: 密码修改安全增强
- [x] `FrontController.updatePassword()` 验证旧密码正确后才更新
- [x] `StuController.updatePassword()` 验证旧密码正确后才更新
- [x] `TeaController.updatePassword()` 验证旧密码正确后才更新
- [x] 前端密码修改表单包含旧密码输入框（学生端+教师端）
- [x] 旧密码错误时密码不会被修改
- [x] 旧密码正确时密码修改成功

## Task 5: 空指针安全保护
- [x] `StudentController.deleteStudent()` 对 null 返回有判空处理
- [x] `StudentController.deleteStudents()` 对 null 返回有判空处理
- [x] `ClassController.deleteClass()` 对 null 返回有判空处理
- [x] 项目编译通过

## Task 6: LoginController 拼写修正
- [x] `admin_useranme` 已修正为 `admin_username`
- [x] 相关引用处同步修正

## Task 7: TeacherController 方法命名修正
- [x] `addStudent` → `addTeacher`
- [x] `deleteStudent` → `deleteTeacher`
- [x] `updateStudent` → `updateTeacher`
- [x] `resetStudentPassword` → `resetTeacherPassword`
- [x] 项目编译通过

## Task 8: 代码重复消除 + 冗余清理
- [x] StuController.java 中保留显式 `import com.zby.demo.entity.Class;`（避免与 java.lang.Class 歧义）
- [x] FrontController 中 newList() 保留
- [x] 项目编译通过

## Task 9: TeacherDao 拼写修正
- [x] `TeacherDao.java` 中 `quertyTeacherByID` 已修正为 `queryTeacherByID`
- [x] `TeacherMapper.xml` 中 select id `quertyTeacherByID` 已修正为 `queryTeacherByID`
- [x] 所有调用处（TeaController + LoginController）已同步修正
- [x] 项目编译通过

## Task 10: 课程列表 teacherId 修复
- [x] `back/course/list.html` 中 teacherId 列正确处理空值（显示"未分配"）
- [x] 课程列表页面正常显示

## Task 11: 全面回归测试
- [x] 管理员：登录成功
- [x] 管理员：班级列表正常
- [x] 管理员：学生列表正常
- [x] 管理员：教师列表正常
- [x] 管理员：课程列表正常
- [x] 管理员：选课详情页面正常
- [x] 管理员：公告列表正常
- [x] 教师（t001）：登录成功
- [x] 教师：课程信息查看正常
- [x] 教师：成绩录入正常
- [x] 教师：信息修改正常
- [x] 教师：密码修改页面含旧密码验证
- [x] 学生（s002）：登录成功
- [x] 学生：选课操作正常
- [x] 学生：成绩查看正常
- [x] 学生：信息修改正常
- [x] 学生：密码修改页面含旧密码验证
- [x] s001 密码已重置为 zuts001
