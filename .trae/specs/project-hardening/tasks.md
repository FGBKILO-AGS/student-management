# Tasks

- [x] Task 1: 修复 BackController 中 @Param 误用
  - 删除 `import org.apache.ibatis.annotations.Param;`
  - 添加 `import org.springframework.web.bind.annotation.RequestParam;`
  - 将 `deleteNotices(@Param("deleteall") String deleteall)` 改为 `deleteNotices(@RequestParam("deleteall") String deleteall)`
  - 编译验证 ✅

- [x] Task 2: 修复 back/course/selectcourse.html 中 Thymeleaf 语法错误
  - 修正第38行三元表达式：`${studentInfo.sumScore != null ? #numbers.formatDecimal(studentInfo.sumScore, 1, 1) : '-'}`
  - 验证页面渲染 ✅

- [x] Task 3: 清理 FrontController 废弃代码
  - 删除 `import javax.sound.midi.Soundbank;` 无意义导入
  - 删除 `toFrontIndex()` 方法（引用不存在模板 front/index）
  - 删除 `toSelectCourse()` 方法（引用不存在模板 front/selectcourse）
  - 保留 `newList()` 方法（不再被调用但保留）
  - 编译验证 ✅

- [x] Task 4: 为密码修改功能增加旧密码验证
  - 修改 FrontController.updatePassword()：增加旧密码参数，验证后再更新 ✅
  - 修改 StuController.updatePassword()：增加旧密码参数，验证后再更新 ✅
  - 修改 TeaController.updatePassword()：增加旧密码参数，验证后再更新 ✅
  - 对应的前端 info.html 密码修改表单增加旧密码输入框 ✅
  - 编译验证 ✅

- [x] Task 5: 增加空指针安全保护
  - StudentController.deleteStudent(): 对 queryStudentByUsername 结果判空 ✅
  - StudentController.deleteStudents(): 对 queryStudentByUsername 结果判空 ✅
  - ClassController.deleteClass(): 对 queryStudentsInClass 结果判空 ✅
  - 编译验证 ✅

- [x] Task 6: 修正 LoginController 拼写错误
  - 将 `admin_useranme` 修正为 `admin_username` ✅
  - 更新 loginController 中 `quertyTeacherByID` → `queryTeacherByID` ✅

- [x] Task 7: 修正 TeacherController 方法命名
  - `addStudent` → `addTeacher` ✅
  - `deleteStudent` → `deleteTeacher` ✅
  - `updateStudent` → `updateTeacher` ✅
  - `resetStudentPassword` → `resetTeacherPassword` ✅

- [x] Task 8: 消除代码重复 + 清理冗余
  - 保留 StuController 中 `import com.zby.demo.entity.Class;`（因通配符导入与 java.lang.Class 产生歧义，需显式导入）
  - FrontController 中 newList() 保留（不再被调用）
  - 编译验证 ✅

- [x] Task 9: 修正 TeacherDao 方法名拼写
  - TeacherDao.java: `quertyTeacherByID` → `queryTeacherByID` ✅
  - TeacherMapper.xml: select id `quertyTeacherByID` → `queryTeacherByID` ✅
  - TeaController.java 调用处同步修正 ✅
  - LoginController.java 调用处同步修正 ✅
  - 编译验证 ✅

- [x] Task 10: 修复 back/course/list.html 空 teacherId 显示
  - 修改 teacherId 列显示为未分配：`th:text="${course.teacherId != null ? course.teacherId : '未分配'}"` ✅

- [x] Task 11: 全面回归测试
  - 管理员：登录、班级列表、学生列表、教师列表、课程列表、选课详情、公告列表 ✅
  - 教师：登录、课程信息、成绩录入、个人信息 ✅
  - 学生：登录、选课、成绩查看、个人信息 ✅
  - 16/16 全部通过 ✅
  - s001 密码已重置为 zuts001 ✅

# Task Dependencies
- Task 1-9 相互独立，可并行执行
- Task 10 依赖 Task 9 完成后进行
- Task 11 依赖 Task 1-10 全部完成后执行
