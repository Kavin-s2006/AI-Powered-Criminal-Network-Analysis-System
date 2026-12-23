# Project: AI-Powered Criminal Network Analysis System

Build a complete, modern, professional, fully functional **AI-Powered Criminal Network Analysis System** using a dark blue professional criminal investigation dashboard design.

## 1. Technology Stack

**Frontend:**
- HTML5
- CSS3
- JavaScript
- React.js

**Backend:**
- Python Flask
- REST API architecture

**Database:**
- MySQL
- Proper database relationships and persistent storage

**AI / Machine Learning:**
- Python
- NetworkX
- Scikit-learn
- Explainable network analysis and anomaly detection

**Network Visualization:**
- Cytoscape.js
- Interactive relationship graphs

## 2. Login & Registration Module

Develop a secure authentication system with:
- Admin registration and login.
- Username and password validation.
- Password hashing.
- Session management.
- Logout functionality.
- Role-based access control.
- Protected dashboard routes.

## 3. Dashboard Module

Create an attractive analytics dashboard displaying:
- Total person records.
- Total investigation cases.
- Total recorded connections.
- Open investigation cases.
- Crime statistics based on available case records.
- Recent investigation activities.
- Network analysis summary.
- Interactive charts and statistics.

Use dynamic data fetched from the MySQL database. Do not use hardcoded statistics.

## 4. Criminal Network Analysis Module

Develop an interactive criminal relationship analysis system.

Features:
- Add and manage person records.
- Record documented relationships between individuals.
- Identify connected groups using NetworkX.
- Display relationships using interactive Cytoscape.js graphs.
- Highlight shared case references.
- Show connection details when clicking a graph node.
- Filter relationships by case and relationship type.
- Allow users to explore network connections.

All relationships must be based on documented and authorized records.

## 5. AI Analysis Module

Implement AI-powered analytical features using Python, NetworkX and Scikit-learn.

Features:
- Analyze recorded relationship patterns.
- Identify unusual network structures.
- Detect anomalies in documented connections.
- Find highly connected nodes using graph metrics.
- Identify connected components and network clusters.
- Generate explainable analysis summaries.
- Display descriptive risk indicators with supporting evidence.
- Show confidence and data limitations where applicable.

Do not classify individuals as criminals or infer guilt from network connections. AI outputs must be explainable and require human verification.

## 6. Case Management Module

Develop a complete case management system.

Features:
- Create new investigation cases.
- Add and manage person records.
- Assign people to relevant cases.
- Record relationship evidence and source references.
- Update case status (Open, Under Review, Closed).
- Search and filter investigation records.
- View individual case details.
- Generate and download investigation reports in PDF or CSV format.

## 7. Database Design

Create properly related MySQL tables:

1. Users
2. Persons
3. Cases
4. Case_Persons
5. Relationships
6. Evidence_Records
7. Analysis_Results
8. Audit_Logs

Ensure proper primary keys, foreign keys, validation and persistent storage.

## 8. UI/UX Design

Use a professional dark blue investigation dashboard theme.

Design requirements:
- Dark navy blue background.
- Blue and cyan highlights.
- Modern sidebar navigation.
- Professional dashboard cards.
- Clean typography.
- Responsive design for desktop, tablet and mobile.
- Interactive graphs and charts.
- Loading indicators and error messages.
- Professional login and registration pages.

Sidebar navigation:
1. Dashboard
2. Person Records
3. Case Management
4. Network Analysis
5. AI Analysis
6. Investigation Reports
7. Settings
8. Logout

## 9. Functional Requirements

IMPORTANT: Every module must be fully functional and connected to the backend and MySQL database.

- No dummy buttons.
- No static dashboard statistics.
- No frontend-only forms.
- All create, read, update and delete operations must work where appropriate.
- Data must persist after page refresh and re-login.
- All API endpoints must be tested.
- Network graphs must use actual database records.
- AI analysis must process actual entered data.
- Reports must contain real stored records.
- Implement proper error handling and validation.
- Include sample fictional data for testing.

## 10. Final Expected Output

Deliver a complete working full-stack web application with:

- React frontend.
- Python Flask backend.
- MySQL database integration.
- Secure authentication.
- Functional dashboard.
- Criminal network visualization.
- AI-powered relationship analysis.
- Case management.
- Investigation report generation.
- Responsive professional UI.

First create the complete project architecture and database schema. Then implement each module step by step. Test frontend, backend, database connectivity and AI functionality before declaring the project complete.

**Important:** This is an academic investigation-support prototype. Use fictional sample data initially, protect personal information, provide explainable findings, and never treat an association or algorithmic indicator as proof of criminal activity.
