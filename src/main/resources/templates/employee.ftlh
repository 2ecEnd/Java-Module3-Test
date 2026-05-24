<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Employee Details</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        table { border-collapse: collapse; width: 100%; max-width: 800px; }
        th, td { border: 1px solid #ddd; padding: 10px; }
        th { background-color: #f2f2f2; width: 30%; }
    </style>
</head>
<body>
<h1>Employee Card</h1>
<table>
    <tr><th>ID</th><td>${employee.id}</td></tr>
    <tr><th>Gender</th><td>${employee.gender}</td></tr>
    <tr><th>Name</th><td>${employee.name.title} ${employee.name.first} ${employee.name.last}</td></tr>
    <tr><th>Email</th><td>${employee.email}</td></tr>
    <tr><th>Date of Birth</th><td>${employee.dateOfBirth.date}</td></tr>
    <tr><th>Age</th><td>${employee.dateOfBirth.age}</td></tr>
    <tr><th>Street</th><td>${employee.location.street.number} ${employee.location.street.name}</td></tr>
    <tr><th>City</th><td>${employee.location.city}</td></tr>
    <tr><th>State</th><td>${employee.location.state}</td></tr>
    <tr><th>Country</th><td>${employee.location.country}</td></tr>
    <tr><th>Postcode</th><td>${employee.location.postcode}</td></tr>
    <tr><th>Coordinates</th><td>${employee.location.coordinates.latitude}, ${employee.location.coordinates.longitude}</td></tr>
    <tr><th>Timezone</th><td>${employee.location.timezone.offset} - ${employee.location.timezone.description}</td></tr>
</table>
</body>
</html>