# Android Studies | Java·XML 모바일 UI 실습

전공 Android 수업에서 화면 배치부터 입력 이벤트, 화면 간 데이터 전달과 고급 위젯까지 독립 앱으로 구현한 실습 모음입니다. 각 폴더가 별도의 Android Studio 프로젝트입니다. 대표 화면은 `SelectPet`의 동물 선택 UI입니다. 시작 체크박스로 선택 카드와 이미지 영역을 열고, 라디오 버튼에서 동물을 고른 뒤 버튼을 누르면 해당 사진이 나타납니다.

![SelectPet 동물 선택과 결과 화면](docs/screenshots/select-pet-cover.png)

## 전체 학습 범위

| 주제 | 프로젝트와 확인 가능한 구현 |
|---|---|
| 화면 기초 | `HelloAndroid`, `2026_ButtonTest-master`, `LayoutTest`, `LinearLayout`에서 텍스트·버튼·입력과 클릭 이벤트, XML 및 Java 화면 구성을 연습 |
| 입력·선택 | `RadioButtonTest`, `SelectPet`, `Project4_2`에서 체크박스·라디오 버튼과 선택에 따른 화면 변화, 이미지 표시를 구현 |
| 계산·결과 | `SimpleCalculator`, `MultiDirectionData`에서 숫자 입력·연산과 두 Activity 사이의 값 전달 및 결과 표시를 실습 |
| 화면 이동 | `ActivitiesTest`, `2026_Dir2_3`에서 버튼으로 Activity를 열고 전달한 데이터를 다음 화면에 표시 |
| 텍스트·고급 위젯 | `CompleteTextViewTest`, `AdvancedWidget`에서 텍스트 관련 속성, 진행·평점·조절 위젯과 날짜·시간 입력을 다룸 |
| 예약·투표 | `Reservation`에서 날짜·시간 선택 흐름을, `PreferenceVoting`에서 시작 화면·투표·결과 화면과 사진별 선택 수를 연결 |
| 탐색·전환 | `TabHostTest`, `ActionBarFragmentTest`, `ViewFlipperTest`, `SlidingDrawer`에서 탭·Fragment·이미지 전환·슬라이딩 패널을 실습 |
| 대화상자·메뉴 | `DialogTest`, `UserDialogTest`, `ContextMenuTest`에서 선택·사용자 입력 대화상자와 메뉴 동작을 구현 |
| 웹 콘텐츠 | `WebViewTest`에서 앱 내부 웹 화면과 이동 버튼을 연결 |

## 대표 사례: SelectPet

`SelectPet/app/src/main/res/layout/activity_main.xml`에서 청록 배경, 분홍 제목·버튼, 흰 선택·이미지 카드를 배치했습니다. `MainActivity.java`는 시작 체크 상태에 따라 카드를 표시하거나 숨기고, 선택을 초기화합니다. 라디오 선택 후 버튼을 누르면 고양이·강아지·햄스터 이미지가 바뀌며, 선택 없이 누르면 안내 Toast를 띄웁니다.

| 시작 | 선택 | 결과 |
|---|---|---|
| ![시작 체크박스 화면](docs/screenshots/select-pet-initial.png) | ![동물 선택 카드](docs/screenshots/select-pet-options.png) | ![고양이 사진 결과](docs/screenshots/select-pet-result.png) |

## 실행

Android Studio에서 원하는 폴더를 별도 프로젝트로 열고 에뮬레이터나 Android 기기에 `app` 모듈을 실행합니다. `SelectPet`은 Java·XML로 작성되었고, 각 예제의 Gradle·Manifest·리소스는 해당 폴더에 있습니다.
